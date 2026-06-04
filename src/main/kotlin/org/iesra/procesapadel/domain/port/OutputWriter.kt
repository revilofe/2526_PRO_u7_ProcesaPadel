package org.iesra.procesapadel.domain.port

import org.iesra.procesapadel.domain.model.Match
import org.iesra.procesapadel.domain.model.PairAssignment
import java.nio.file.Path

/**
 * Ejemplo de interfaz para escribir los artefactos de salida.
 */
interface OutputWriter {
    fun writePairs(outputDirectory: Path, tournament: String, pairs: List<PairAssignment>)
    fun writeMatches(outputDirectory: Path, tournament: String, matches: List<Match>)
}
