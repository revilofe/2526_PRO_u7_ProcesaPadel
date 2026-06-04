package org.iesra.procesapadel.infrastructure

import org.iesra.procesapadel.domain.model.ParseResult
import org.iesra.procesapadel.domain.model.PlayerFile
import org.iesra.procesapadel.domain.model.PlayerLevel
import org.iesra.procesapadel.domain.model.TimeSlot
import kotlin.io.path.Path
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class TextPlayerParserTest {

    private val parser = TextPlayerParser()

    @Test
    fun `parsea un jugador valido`() {
        val content = """
            Nombre: Ana
            Apellidos: García López
            Nivel: intermedio
            Horario = tarde
        """.trimIndent()

        val result = parser.parse(PlayerFile(Path("ana-garcia.txt")), content)

        val success = assertIs<ParseResult.Success>(result)
        assertEquals("Ana", success.player.name)
        assertEquals("García López", success.player.surname)
        assertEquals(PlayerLevel.INTERMEDIO, success.player.level)
        assertEquals(TimeSlot.TARDE, success.player.preferredSlot)
    }

    @Test
    fun `rechaza nivel no exacto`() {
        val content = """
            Nombre: Carlos
            Apellidos: Peña Mora
            Nivel: iniciacion
            Horario = mañana
        """.trimIndent()

        val result = parser.parse(PlayerFile(Path("carlos-pena.txt")), content)

        val error = assertIs<ParseResult.Error>(result)
        assertEquals("nivel no reconocido, queda sin inscripción válida.", error.issue.message)
    }

    @Test
    fun `rechaza horario no exacto`() {
        val content = """
            Nombre: Clara
            Apellidos: Rojas Méndez
            Nivel: intermedio
            Horario = manana
        """.trimIndent()

        val result = parser.parse(PlayerFile(Path("horario-invalido.txt")), content)

        val error = assertIs<ParseResult.Error>(result)
        assertEquals("horario no reconocido, queda sin inscripción válida.", error.issue.message)
    }
}
