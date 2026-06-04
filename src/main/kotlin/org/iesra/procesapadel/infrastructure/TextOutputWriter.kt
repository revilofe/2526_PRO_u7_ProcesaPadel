package org.iesra.procesapadel.infrastructure

import org.iesra.procesapadel.domain.model.Match
import org.iesra.procesapadel.domain.model.PairAssignment
import org.iesra.procesapadel.domain.port.OutputWriter
import java.nio.file.Path
import kotlin.io.path.writeText

class TextOutputWriter : OutputWriter {

    override fun writePairs(outputDirectory: Path, tournament: String, pairs: List<PairAssignment>) {
        val lines = buildList {
            add("pareja|jugador1|jugador2|nivel|franja")
            pairs.forEach { pair ->
                add(
                    listOf(
                        pair.id,
                        pair.firstPlayer.fullName,
                        pair.secondPlayer.fullName,
                        pair.level.displayValue,
                        pair.slot.displayValue,
                    ).joinToString(SEPARATOR),
                )
            }
        }

        outputDirectory.resolve("$tournament-parejas.csv").writeText(lines.joinToString(System.lineSeparator()))
    }

    override fun writeMatches(outputDirectory: Path, tournament: String, matches: List<Match>) {
        val text = matches.joinToString(System.lineSeparator() + System.lineSeparator()) { match ->
            buildString {
                appendLine("[${match.id}]")
                appendLine("Nivel: ${match.level.displayValue}")
                appendLine("Franja: ${match.slot.displayValue}")
                appendLine("${match.firstPair.id}: ${match.firstPair.playersText()}")
                append("${match.secondPair.id}: ${match.secondPair.playersText()}")
            }
        }

        outputDirectory.resolve("$tournament-partidos.txt").writeText(text)
    }

    companion object {
        private const val SEPARATOR = "|"
    }
}
