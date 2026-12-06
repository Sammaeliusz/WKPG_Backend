package com.wkgp.dataSources

import com.wkgp.model.Player
import com.wkgp.model.Score
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

/**
 * Scores repository
 *
 */
@Repository
interface ScoresRepository : CrudRepository<Score, Long> {
    /**
     * Returns all scores by players
     *
     * @param player
     * @return the scores
     */
    fun findAllByPlayer(player: Player): List<Score>

    /**
     * Returns first score by player
     *
     * @param player
     * @return the score
     */
    fun findFirstByPlayer(player: Player): Score
}
