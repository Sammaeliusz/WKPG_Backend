package com.wkgp.dataSources

import com.wkgp.model.Player
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

/**
 * Player repository
 *
 */
@Repository
<<<<<<< Updated upstream
interface PlayerRepository : CrudRepository<Player, Long>{
    fun findById(id: Int): Player?;
    fun findByName(@Param("name") name: String): Player?;
    fun findByEmailIsLikeIgnoreCaseAndPin(email: String, PIN:Int): Player?

}
=======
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
}
>>>>>>> Stashed changes
