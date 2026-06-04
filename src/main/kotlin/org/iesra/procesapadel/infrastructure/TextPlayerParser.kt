package org.iesra.procesapadel.infrastructure

import org.iesra.procesapadel.domain.model.FileIssue
import org.iesra.procesapadel.domain.model.ParseResult
import org.iesra.procesapadel.domain.model.Player
import org.iesra.procesapadel.domain.model.PlayerFile
import org.iesra.procesapadel.domain.model.PlayerLevel
import org.iesra.procesapadel.domain.model.TimeSlot
import org.iesra.procesapadel.domain.port.PlayerParser
import kotlin.io.path.name

class TextPlayerParser : PlayerParser {

    override fun parse(file: PlayerFile, content: String): ParseResult {
        val fields = parseFields(content)
        val fileName = file.path.name

        val name = requiredField(fields, FIELD_NAME, fileName) ?: return missingField(fileName, FIELD_NAME)
        val surname = requiredField(fields, FIELD_SURNAME, fileName) ?: return missingField(fileName, FIELD_SURNAME)
        val rawLevel = requiredField(fields, FIELD_LEVEL, fileName) ?: return missingField(fileName, FIELD_LEVEL)
        val rawSlot = requiredField(fields, FIELD_SLOT, fileName) ?: return missingField(fileName, FIELD_SLOT)

        val level = PlayerLevel.fromInput(rawLevel)
            ?: return ParseResult.Error(FileIssue("archivo $fileName", "nivel no reconocido, queda sin inscripción válida."))

        val slot = TimeSlot.fromInput(rawSlot)
            ?: return ParseResult.Error(FileIssue("archivo $fileName", "horario no reconocido, queda sin inscripción válida."))

        return ParseResult.Success(
            Player(
                fileName = fileName,
                name = name,
                surname = surname,
                level = level,
                preferredSlot = slot,
            ),
        )
    }

    private fun parseFields(content: String): Map<String, String> = content
        .lineSequence()
        .map(String::trim)
        .filter(String::isNotEmpty)
        .mapNotNull(::parseLine)
        .associate { (key, value) -> key.lowercase() to value }

    private fun parseLine(line: String): Pair<String, String>? {
        val separatorIndex = listOf(line.indexOf(':'), line.indexOf('='))
            .filter { it >= 0 }
            .minOrNull()
            ?: return null

        val key = line.substring(0, separatorIndex).trim()
        val value = line.substring(separatorIndex + 1).trim()
        return key to value
    }

    private fun requiredField(fields: Map<String, String>, field: String, fileName: String): String? =
        fields[field.lowercase()]?.takeIf(String::isNotBlank)

    private fun missingField(fileName: String, field: String): ParseResult.Error =
        ParseResult.Error(FileIssue("archivo $fileName", "falta el campo $field, queda sin inscripción válida."))

    companion object {
        private const val FIELD_NAME = "Nombre"
        private const val FIELD_SURNAME = "Apellidos"
        private const val FIELD_LEVEL = "Nivel"
        private const val FIELD_SLOT = "Horario"
    }
}
