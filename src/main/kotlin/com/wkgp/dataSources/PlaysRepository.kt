package com.wkgp.dataSources

import com.wkgp.model.Play
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

/**
 * Plays repository
 *
 */
@Repository
interface PlaysRepository : JpaRepository<Play, Int> {
    /**
     * Returns all plays by game ids
     *
     * @param gameId the game id
     * @return the plays
     */
    fun findAllByGameId(gameId: Int): List<Play>

    /**
     * Returns all plays by date of play between
     *
     * @param from
     * @param to
     * @return the plays
     */
    fun findAllByDateOfPlayBetween(from: LocalDate, to: LocalDate): List<Play>

    /**
     * Returns all plays by game id and date of play between
     *
     * @param gameId the game id
     * @param from
     * @param to
     * @return the plays
     */
    fun findAllByGameIdAndDateOfPlayBetween(gameId: Int, from: LocalDate, to: LocalDate): List<Play>

    /**
     * Returns all plays by player ids
     *
     * @param playerId the player id
     * @return the plays
     */
    @Query("SELECT DISTINCT p FROM Play p JOIN p.scores s WHERE s.player.id = :playerId")
    fun findAllByPlayerId(@Param("playerId") playerId: Int): List<Play>
}
