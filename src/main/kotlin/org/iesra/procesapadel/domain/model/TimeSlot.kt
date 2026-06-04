package org.iesra.procesapadel.domain.model

enum class TimeSlot(
    val inputValue: String,
    val displayValue: String,
) {
    MANANA("mañana", "mañana"),
    TARDE("tarde", "tarde"),
    INDIFERENTE("indiferente", "indiferente"),
    ;

    companion object {
        fun fromInput(value: String): TimeSlot? = entries.firstOrNull { it.inputValue == value }
    }
}
