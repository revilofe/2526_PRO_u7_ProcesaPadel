package org.iesra.procesapadel.infrastructure

import org.iesra.procesapadel.domain.model.PlayerFile
import org.iesra.procesapadel.domain.port.PlayerFileRepository
import java.nio.file.Path
import kotlin.io.path.ExperimentalPathApi
import kotlin.io.path.createDirectories
import kotlin.io.path.exists
import kotlin.io.path.isDirectory
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.moveTo
import kotlin.io.path.name
import kotlin.io.path.readText

class FileSystemPlayerFileRepository : PlayerFileRepository {

    override fun findInputFiles(inputDirectory: Path): List<PlayerFile> {
        require(inputDirectory.exists()) { "El directorio no existe: $inputDirectory" }
        require(inputDirectory.isDirectory()) { "La ruta no es un directorio: $inputDirectory" }

        return inputDirectory
            .listDirectoryEntries("*.txt")
            .sortedBy { it.name }
            .map(::PlayerFile)
    }

    override fun readText(file: PlayerFile): String = file.path.readText()

    @OptIn(ExperimentalPathApi::class)
    override fun moveToProcessed(file: PlayerFile, inputDirectory: Path) {
        val processedDirectory = inputDirectory.resolve(PROCESSED_DIRECTORY)
        processedDirectory.createDirectories()

        val target = processedDirectory.resolve(file.path.name)
        file.path.moveTo(target, overwrite = true)
    }

    companion object {
        private const val PROCESSED_DIRECTORY = "procesados"
    }
}
