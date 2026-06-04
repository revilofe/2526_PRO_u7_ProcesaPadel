package org.iesra.procesapadel.domain.service

import org.iesra.procesapadel.domain.model.PairAssignment
import org.iesra.procesapadel.domain.model.Player
import org.iesra.procesapadel.domain.model.PlayerLevel
import org.iesra.procesapadel.domain.model.TimeSlot
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultMatchSchedulerTest {

    private val scheduler = DefaultMatchScheduler()

    @Test
    fun `crea partidos entre parejas del mismo nivel y franja`() {
        val pairs = listOf(pair("P1", TimeSlot.TARDE), pair("P2", TimeSlot.TARDE), pair("P3", TimeSlot.MANANA))

        val result = scheduler.createMatches(pairs)

        assertEquals(1, result.matches.size)
        assertEquals("Partido-1", result.matches.first().id)
        assertEquals("pareja P3", result.issues.first().source)
    }

    private fun pair(id: String, slot: TimeSlot): PairAssignment = PairAssignment(
        id = id,
        firstPlayer = player("Ana$id"),
        secondPlayer = player("Marta$id"),
        level = PlayerLevel.INTERMEDIO,
        slot = slot,
    )

    private fun player(name: String) = Player(
        fileName = "$name.txt",
        name = name,
        surname = "Prueba",
        level = PlayerLevel.INTERMEDIO,
        preferredSlot = TimeSlot.TARDE,
    )
}
