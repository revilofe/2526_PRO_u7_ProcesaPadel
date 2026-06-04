package org.iesra.procesapadel.domain.model

enum class PlayerLevel(
    val inputValue: String,
    val displayValue: String,
) {
    INICIACION("iniciación", "INICIACIÓN"),
    INTERMEDIO("intermedio", "INTERMEDIO"),
    AVANZADO("avanzado", "AVANZADO"),
    ;

    companion object {
        fun fromInput(value: String): PlayerLevel? = entries.firstOrNull { it.inputValue == value }
    }
}
