package org.iesra.procesapadel.domain.model

data class PairingResult(
    val pairs: List<PairAssignment>,
    val issues: List<FileIssue>,
)
