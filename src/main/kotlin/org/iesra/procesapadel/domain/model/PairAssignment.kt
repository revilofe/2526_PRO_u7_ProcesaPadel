package org.iesra.procesapadel.domain.model

data class PairAssignment(
    val id: String,
    val firstPlayer: Player,
    val secondPlayer: Player,
    val level: PlayerLevel,
    val slot: TimeSlot,
) {
    fun playersText(): String = "${firstPlayer.fullName} / ${secondPlayer.fullName}"
}
