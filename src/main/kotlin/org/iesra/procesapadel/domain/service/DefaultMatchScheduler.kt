package org.iesra.procesapadel.domain.service

import org.iesra.procesapadel.domain.model.FileIssue
import org.iesra.procesapadel.domain.model.Match
import org.iesra.procesapadel.domain.model.MatchSchedulingResult
import org.iesra.procesapadel.domain.model.PairAssignment
import org.iesra.procesapadel.domain.port.MatchScheduler

class DefaultMatchScheduler : MatchScheduler {

    override fun createMatches(pairs: List<PairAssignment>): MatchSchedulingResult {
        val matches = mutableListOf<Match>()
        val issues = mutableListOf<FileIssue>()

        pairs.groupBy { it.level to it.slot }.forEach { (_, groupedPairs) ->
            groupedPairs.chunked(PAIRS_PER_MATCH).forEach { chunk ->
                if (chunk.size < PAIRS_PER_MATCH) {
                    val pair = chunk.first()
                    issues.add(
                        FileIssue(
                            "pareja ${pair.id}",
                            "queda pendiente porque no hay otra pareja de nivel ${pair.level.displayValue} en la franja ${pair.slot.displayValue}.",
                        ),
                    )
                    return@forEach
                }

                matches.add(
                    Match(
                        id = "Partido-${matches.size + 1}",
                        firstPair = chunk[0],
                        secondPair = chunk[1],
                        level = chunk[0].level,
                        slot = chunk[0].slot,
                    ),
                )
            }
        }

        return MatchSchedulingResult(matches = matches, issues = issues)
    }

    companion object {
        private const val PAIRS_PER_MATCH = 2
    }
}
