package org.iesra.procesapadel.application

import org.iesra.procesapadel.cli.CliOptions
import java.nio.file.Files
import kotlin.io.path.Path
import kotlin.io.path.copyTo
import kotlin.io.path.exists
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.name
import kotlin.io.path.readText
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PadelProcessingApplicationTest {

    @Test
    fun `procesa la bateria completa de ficheros`() {
        val inputDirectory = Files.createTempDirectory("procesa-padel-test")
        copyExampleFilesTo(inputDirectory)

        PadelProcessingApplication().run(CliOptions(tournament = "PADEL-1", path = inputDirectory))

        val pairsFile = inputDirectory.resolve("PADEL-1-parejas.csv")
        val matchesFile = inputDirectory.resolve("PADEL-1-partidos.txt")
        val processedFiles = inputDirectory.resolve("procesados").listDirectoryEntries("*.txt")

        assertTrue(pairsFile.exists())
        assertTrue(matchesFile.exists())
        assertEquals(18, processedFiles.size)
        assertTrue(pairsFile.readText().contains("P3|Sergio Castro Ríos|Ana García López|INTERMEDIO|tarde"))
        assertTrue(matchesFile.readText().contains("[Partido-1]"))
    }

    private fun copyExampleFilesTo(targetDirectory: java.nio.file.Path) {
        Path("src/test/resources/jugadores-ejemplo")
            .listDirectoryEntries("*.txt")
            .forEach { source -> source.copyTo(targetDirectory.resolve(source.name)) }
    }
}
