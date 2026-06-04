package org.iesra.procesapadel.domain.model

data class Match(
    val id: String,
    val firstPair: PairAssignment,
    val secondPair: PairAssignment,
    val level: PlayerLevel,
    val slot: TimeSlot,
)
