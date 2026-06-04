package org.iesra.procesapadel.domain.service

import org.iesra.procesapadel.domain.model.ProcessingSummary

class SummaryPrinter {

    fun print(summary: ProcessingSummary) {
        println("Ficheros procesados: ${summary.processedFiles}")
        println("Ficheros con errores: ${summary.filesWithErrors}")
        println("Jugadores válidos: ${summary.validPlayers}")
        println("Parejas creadas: ${summary.pairs.size}")
        println("Partidos creados: ${summary.matches.size}")
        println()
        printPairSummary(summary)
        println()
        printIssues(summary)
    }

    private fun printPairSummary(summary: ProcessingSummary) {
        println("Resumen de parejas:")
        val pairsByLevelAndSlot = summary.pairs.groupBy { it.level to it.slot }

        if (pairsByLevelAndSlot.isEmpty()) {
            println("- No se han creado parejas.")
            return
        }

        pairsByLevelAndSlot.forEach { (levelAndSlot, pairs) ->
            val (level, slot) = levelAndSlot
            val noun = if (pairs.size == 1) "pareja" else "parejas"
            println("- ${level.displayValue} ${slot.displayValue}: ${pairs.size} $noun")
        }
    }

    private fun printIssues(summary: ProcessingSummary) {
        println("Incidencias:")
        if (summary.issues.isEmpty()) {
            println("- No hay incidencias.")
            return
        }

        summary.issues.forEach { issue ->
            println("- ${issue.source}: ${issue.message}")
        }
    }
}
