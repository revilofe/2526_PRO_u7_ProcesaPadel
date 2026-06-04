package org.iesra.procesapadel.domain.service

import org.iesra.procesapadel.domain.model.FileIssue
import org.iesra.procesapadel.domain.model.PairAssignment
import org.iesra.procesapadel.domain.model.PairingResult
import org.iesra.procesapadel.domain.model.Player
import org.iesra.procesapadel.domain.model.PlayerLevel
import org.iesra.procesapadel.domain.model.TimeSlot
import org.iesra.procesapadel.domain.port.PairMaker

class DefaultPairMaker : PairMaker {

    override fun createPairs(players: List<Player>): PairingResult {
        val pairs = mutableListOf<PairAssignment>()
        val issues = mutableListOf<FileIssue>()
        val pairCountersByLevel = mutableMapOf<PlayerLevel, MutableMap<TimeSlot, Int>>()

        val playersByLevel = players.groupBy(Player::level)
        PlayerLevel.entries.forEach { level ->
            val levelPlayers = playersByLevel[level].orEmpty()
            val sortedPlayers = levelPlayers.sortedWith(compareBy(Player::surname, Player::name))
            sortedPlayers.chunked(PAIR_SIZE).forEach { chunk ->
                if (chunk.size < PAIR_SIZE) {
                    val player = chunk.first()
                    issues.add(FileIssue("jugador/a ${player.fullName}", "queda sin pareja en el nivel ${player.level.displayValue}."))
                    return@forEach
                }

                val slot = choosePairSlot(chunk[0], chunk[1], level, pairCountersByLevel)
                pairs.add(
                    PairAssignment(
                        id = "P${pairs.size + 1}",
                        firstPlayer = chunk[0],
                        secondPlayer = chunk[1],
                        level = level,
                        slot = slot,
                    ),
                )
                pairCountersByLevel.getOrPut(level) { mutableMapOf() }.increase(slot)
            }
        }

        return PairingResult(pairs = pairs, issues = issues)
    }

    private fun choosePairSlot(
        firstPlayer: Player,
        secondPlayer: Player,
        level: PlayerLevel,
        pairCountersByLevel: Map<PlayerLevel, Map<TimeSlot, Int>>,
    ): TimeSlot {
        val firstSlot = firstPlayer.preferredSlot
        val secondSlot = secondPlayer.preferredSlot

        if (firstSlot == secondSlot && firstSlot != TimeSlot.INDIFERENTE) return firstSlot
        if (firstSlot == TimeSlot.INDIFERENTE && secondSlot != TimeSlot.INDIFERENTE) return secondSlot
        if (secondSlot == TimeSlot.INDIFERENTE && firstSlot != TimeSlot.INDIFERENTE) return firstSlot

        return lessUsedSlot(level, pairCountersByLevel)
    }

    private fun lessUsedSlot(
        level: PlayerLevel,
        pairCountersByLevel: Map<PlayerLevel, Map<TimeSlot, Int>>,
    ): TimeSlot {
        val counters = pairCountersByLevel[level].orEmpty()
        val morningPairs = counters[TimeSlot.MANANA] ?: 0
        val afternoonPairs = counters[TimeSlot.TARDE] ?: 0

        return if (morningPairs <= afternoonPairs) TimeSlot.MANANA else TimeSlot.TARDE
    }

    private fun MutableMap<TimeSlot, Int>.increase(slot: TimeSlot) {
        this[slot] = (this[slot] ?: 0) + 1
    }

    companion object {
        private const val PAIR_SIZE = 2
    }
}
