package org.iesra.procesapadel.domain.port

import org.iesra.procesapadel.domain.model.MatchSchedulingResult
import org.iesra.procesapadel.domain.model.PairAssignment

interface MatchScheduler {
    fun createMatches(pairs: List<PairAssignment>): MatchSchedulingResult
}
