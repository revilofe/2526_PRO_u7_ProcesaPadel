package org.iesra.procesapadel.domain.model

/**
 * Resume el resultado final de la ejecución.
 *
 * Esta clase todavía es mínima, pero sirve para enseñar que el resumen también puede modelarse como un objeto.
 */
data class ProcessingSummary(
    val processedFiles: Int,
    val filesWithErrors: Int,
    val validPlayers: Int,
    val pairs: List<PairAssignment>,
    val matches: List<Match>,
    val issues: List<FileIssue>,
)
