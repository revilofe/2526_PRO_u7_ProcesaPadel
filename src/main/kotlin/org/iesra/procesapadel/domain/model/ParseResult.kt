package org.iesra.procesapadel.domain.model

sealed interface ParseResult {
    data class Success(val player: Player) : ParseResult
    data class Error(val issue: FileIssue) : ParseResult
}
