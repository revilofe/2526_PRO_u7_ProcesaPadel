package org.iesra.procesapadel.domain.model

data class MatchSchedulingResult(
    val matches: List<Match>,
    val issues: List<FileIssue>,
)
