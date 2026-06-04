package org.iesra.procesapadel.domain.port

import org.iesra.procesapadel.domain.model.PairingResult
import org.iesra.procesapadel.domain.model.Player

/**
 * Ejemplo de interfaz para crear parejas.
 *
 * Didácticamente interesa porque permite explicar polimorfismo:
 * podría haber distintas estrategias de asignación y todas implementar
 * la misma interfaz.
 */
interface PairMaker {
    fun createPairs(players: List<Player>): PairingResult
}
