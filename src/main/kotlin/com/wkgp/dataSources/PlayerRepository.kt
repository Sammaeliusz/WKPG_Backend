package com.wkgp.dataSources

import com.wkgp.model.Player
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

/**
 * Player repository
 *
 */
@Repository
interface PlayerRepository : JpaRepository<Player, Int> {
    /**
     * Returns the player by email ignore case
     *
     * @param email
     * @return the player
     */
    fun findByEmailIgnoreCase(email: String): Player?

    /**
     * Returns the player by (email ignore case) and pin
     *
     * @param email
     * @param pin
     * @return the player
     */
    fun findByEmailIgnoreCaseAndPin(email: String, pin: Int): Player?

    /**
     * Returns the player by name ignore case
     *
     * @param name
     * @return the player
     */
    fun findByNameIgnoreCase(name: String): Player?

    fun findByEmail(email: String): Player?
}
