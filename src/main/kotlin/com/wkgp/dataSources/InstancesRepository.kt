package com.wkgp.dataSources

import com.wkgp.model.BoardGame
import com.wkgp.model.Instance
import com.wkgp.model.Player
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

/**
 * Instances repository
 *
 */
@Repository
<<<<<<< Updated upstream
interface InstancesRepository : CrudRepository<Instance, Long> {
    fun findAllByPlayer(player: Player): MutableList<Instance>
    fun findAllByAvailable(available: Boolean): MutableList<Instance>
    fun findAllByGame(game: BoardGame): MutableList<Instance>
    fun findAllByPlayerAndGame(player: Player, game: BoardGame): MutableList<Instance>
    fun findAllByPlayerAndId(player: Player, id: Long): Instance
    fun findAllByPlayerAndAvailable(player: Player?, available: Boolean): MutableList<Instance>
=======
interface InstancesRepository : JpaRepository<Instance, Int> {
    /**
     * Returns the all by player ids
     *
     * @param playerId the player id
     * @return the instances
     */
    fun findAllByPlayerId(playerId: Int): List<Instance>

    /**
     * Returns instances by id
     *
     * @param id
     * @param playerId the player id
     * @return the instance
     */
    fun findByIdAndPlayerId(id: Int, playerId: Int): Instance?

    /**
     * Returns instances all by player id and availability
     *
     * @param playerId the player id
     * @param available
     * @return the instances
     */
    fun findAllByPlayerIdAndAvailable(playerId: Int, available: Boolean): List<Instance>

    /**
     * Returns instances of game owned by player
     *
     * @param playerId the player id
     * @param gameId the game id
     * @return the instances
     */
    fun findAllByPlayerIdAndGameId(playerId: Int, gameId: Int): List<Instance>
>>>>>>> Stashed changes
}
