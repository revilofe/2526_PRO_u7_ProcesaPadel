package org.iesra.procesapadel.domain.service

import org.iesra.procesapadel.domain.model.Player
import org.iesra.procesapadel.domain.model.PlayerLevel
import org.iesra.procesapadel.domain.model.TimeSlot
import kotlin.test.Test
import kotlin.test.assertEquals

class DefaultPairMakerTest {

    private val pairMaker = DefaultPairMaker()

    @Test
    fun `crea parejas por nivel y registra jugador sin pareja`() {
        val players = listOf(
            player("marta.txt", "Marta", "Ruiz Cano", PlayerLevel.INTERMEDIO, TimeSlot.TARDE),
            player("ana.txt", "Ana", "García López", PlayerLevel.INTERMEDIO, TimeSlot.TARDE),
            player("sergio.txt", "Sergio", "Castro Ríos", PlayerLevel.INTERMEDIO, TimeSlot.TARDE),
        )

        val result = pairMaker.createPairs(players)

        assertEquals(1, result.pairs.size)
        assertEquals("P1", result.pairs.first().id)
        assertEquals("Sergio Castro Ríos", result.pairs.first().firstPlayer.fullName)
        assertEquals("Ana García López", result.pairs.first().secondPlayer.fullName)
        assertEquals("jugador/a Marta Ruiz Cano", result.issues.first().source)
    }

    @Test
    fun `resuelve conflictos de franja por menor carga dentro del nivel`() {
        val players = listOf(
            player("laura.txt", "Laura", "Blanco Díaz", PlayerLevel.INICIACION, TimeSlot.TARDE),
            player("irene.txt", "Irene", "Gómez Solís", PlayerLevel.INICIACION, TimeSlot.MANANA),
            player("carlos.txt", "Carlos", "Peña Mora", PlayerLevel.INICIACION, TimeSlot.MANANA),
            player("diego.txt", "Diego", "Santos Vera", PlayerLevel.INICIACION, TimeSlot.TARDE),
        )

        val result = pairMaker.createPairs(players)

        assertEquals(TimeSlot.MANANA, result.pairs[0].slot)
        assertEquals(TimeSlot.TARDE, result.pairs[1].slot)
    }

    private fun player(
        fileName: String,
        name: String,
        surname: String,
        level: PlayerLevel,
        slot: TimeSlot,
    ) = Player(fileName, name, surname, level, slot)
}
