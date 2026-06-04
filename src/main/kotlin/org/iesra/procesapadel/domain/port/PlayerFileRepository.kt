package org.iesra.procesapadel.domain.port

import org.iesra.procesapadel.domain.model.PlayerFile
import java.nio.file.Path

/**
 * Ejemplo de interfaz para acceso a ficheros.
 *
 * Aquí se puede explicar el patrón repositorio de forma básica:
 * el resto del programa no necesita saber cómo se leen o mueven los ficheros.
 */
interface PlayerFileRepository {
    fun findInputFiles(inputDirectory: Path): List<PlayerFile>
    fun readText(file: PlayerFile): String
    fun moveToProcessed(file: PlayerFile, inputDirectory: Path)
}
