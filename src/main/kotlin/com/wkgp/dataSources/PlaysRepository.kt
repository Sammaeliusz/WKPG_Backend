package com.wkgp.dataSources

import com.wkgp.model.Play
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

@Repository
interface PlaysRepository : JpaRepository<Play, Int> {
    fun findAllByGameId(gameId: Int): List<Play>
    fun findAllByDateOfPlayBetween(from: LocalDate, to: LocalDate): List<Play>
    fun findAllByGameIdAndDateOfPlayBetween(gameId: Int, from: LocalDate, to: LocalDate): List<Play>

    @Query("SELECT DISTINCT p FROM Play p JOIN p.scores s WHERE s.player.id = :playerId")
    fun findAllByPlayerId(@Param("playerId") playerId: Int): List<Play>
}
