package org.iesra.procesapadel.domain.port

import org.iesra.procesapadel.domain.model.ParseResult
import org.iesra.procesapadel.domain.model.PlayerFile

/**
 * Ejemplo de interfaz para transformar un fichero en un objeto del dominio.
 */
interface PlayerParser {
    fun parse(file: PlayerFile, content: String): ParseResult
}
