package org.iesra.procesapadel.domain.model

data class Player(
    val fileName: String,
    val name: String,
    val surname: String,
    val level: PlayerLevel,
    val preferredSlot: TimeSlot,
) {
    val fullName: String = "$name $surname"
}
