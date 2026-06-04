package org.iesra.procesapadel.domain.model

/**
 * Representa un problema detectado durante el procesamiento.
 *
 * Es un ejemplo de objeto de dominio sencillo: da nombre y estructura
 * a una idea del problema en lugar de usar variables sueltas.
 */
data class FileIssue(
    val source: String,
    val message: String,
)
