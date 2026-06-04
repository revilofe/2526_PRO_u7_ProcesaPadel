package org.iesra.procesapadel.application

import org.iesra.procesapadel.cli.CliOptions
import org.iesra.procesapadel.domain.model.FileIssue
import org.iesra.procesapadel.domain.model.ParseResult
import org.iesra.procesapadel.domain.model.Player
import org.iesra.procesapadel.domain.model.PlayerFile
import org.iesra.procesapadel.domain.model.ProcessingSummary
import org.iesra.procesapadel.domain.port.MatchScheduler
import org.iesra.procesapadel.domain.port.OutputWriter
import org.iesra.procesapadel.domain.port.PairMaker
import org.iesra.procesapadel.domain.port.PlayerFileRepository
import org.iesra.procesapadel.domain.port.PlayerParser
import org.iesra.procesapadel.domain.service.DefaultMatchScheduler
import org.iesra.procesapadel.domain.service.DefaultPairMaker
import org.iesra.procesapadel.domain.service.SummaryPrinter
import org.iesra.procesapadel.infrastructure.FileSystemPlayerFileRepository
import org.iesra.procesapadel.infrastructure.TextOutputWriter
import org.iesra.procesapadel.infrastructure.TextPlayerParser

/**
 * Coordina el caso de uso principal del programa.
 *
 * Se comporta como orquestador: no interpreta ficheros ni decide reglas de parejas,
 * solo coordina objetos con responsabilidades más pequeñas.
 */
class PadelProcessingApplication(
    private val fileRepository: PlayerFileRepository = FileSystemPlayerFileRepository(),
    private val playerParser: PlayerParser = TextPlayerParser(),
    private val pairMaker: PairMaker = DefaultPairMaker(),
    private val matchScheduler: MatchScheduler = DefaultMatchScheduler(),
    private val outputWriter: OutputWriter = TextOutputWriter(),
    private val summaryPrinter: SummaryPrinter = SummaryPrinter(),
) {

    /**
     * Ejecuta el flujo principal del programa.
     *
     * @param options opciones recibidas desde la línea de comandos.
     */
    fun run(options: CliOptions) {
        println("Torneo recibido: ${options.tournament}")
        println("Directorio de trabajo: ${options.path}")
        println()

        val inputFiles = fileRepository.findInputFiles(options.path)
        val readResult = readPlayers(inputFiles, options)
        val pairingResult = pairMaker.createPairs(readResult.players)
        val matchResult = matchScheduler.createMatches(pairingResult.pairs)
        val issues = readResult.issues + pairingResult.issues + matchResult.issues

        outputWriter.writePairs(options.path, options.tournament, pairingResult.pairs)
        outputWriter.writeMatches(options.path, options.tournament, matchResult.matches)

        val summary = ProcessingSummary(
            processedFiles = inputFiles.size,
            filesWithErrors = readResult.issues.size,
            validPlayers = readResult.players.size,
            pairs = pairingResult.pairs,
            matches = matchResult.matches,
            issues = issues,
        )
        summaryPrinter.print(summary)
    }

    private fun readPlayers(inputFiles: List<PlayerFile>, options: CliOptions): ReadPlayersResult {
        val players = mutableListOf<Player>()
        val issues = mutableListOf<FileIssue>()

        inputFiles.forEach { file ->
            when (val parseResult = playerParser.parse(file, fileRepository.readText(file))) {
                is ParseResult.Success -> players.add(parseResult.player)
                is ParseResult.Error -> issues.add(parseResult.issue)
            }
            fileRepository.moveToProcessed(file, options.path)
        }

        return ReadPlayersResult(players = players, issues = issues)
    }

    private data class ReadPlayersResult(
        val players: List<Player>,
        val issues: List<FileIssue>,
    )
}
