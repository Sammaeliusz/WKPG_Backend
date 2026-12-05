package com.wkgp.services

import com.wkgp.dataSources.BorrowingsRepository
import com.wkgp.dataSources.InstancesRepository
import com.wkgp.dataSources.PlaysRepository
import com.wkgp.dto.*
import org.springframework.stereotype.Service
import java.time.LocalDate

/**
 * Statistics service
 *
 * @constructor Creates a new StatisticsService
 * @property playsRepo the plays repo
 * @property instancesRepo the instances repo
 * @property borrowingsRepo the borrowings repo
 */
@Service
class StatisticsService(
    private val playsRepo: PlaysRepository,
    private val instancesRepo: InstancesRepository,
    private val borrowingsRepo: BorrowingsRepository
) {
    /**
     * Returns the play statistics
     *
     * @param gameId the game id
     * @param from
     * @param to
     * @return the play statistics report
     */
    fun getPlayStatistics(gameId: Int?, from: LocalDate, to: LocalDate): PlayStatisticsReport {
        val plays = if (gameId != null) {
            playsRepo.findAllByGameIdAndDateOfPlayBetween(gameId, from, to)
        } else {
            playsRepo.findAllByDateOfPlayBetween(from, to)
        }

        val avgMinutes = if (plays.isEmpty()) {
            0.0
        } else {
            plays.map { it.playtime.toSecondOfDay() / 60.0 }.average()
        }

        val scoresByPlayer = plays.flatMap { it.scores }.groupBy { it.player }
        val playerStats = scoresByPlayer.map { (player, scores) ->
            PlayerPlayStats(
                playerId = player.id!!,
                playerName = player.name,
                gamesPlayed = scores.size,
                wins = scores.count { it.place == 1 },
                averagePoints = scores.map { it.points }.average()
            )
        }.sortedByDescending { it.wins }

        return PlayStatisticsReport(
            gameId = gameId,
            from = from,
            to = to,
            totalPlays = plays.size,
            averagePlaytimeMinutes = avgMinutes,
            playerBreakdown = playerStats
        )
    }

    /**
     * Returns the game statistics
     *
     * @param playerId the player id
     * @param gameId the game id
     * @param from
     * @param to
     * @return the game statistics report
     */
    fun getGameStatistics(
        playerId: Int,
        gameId: Int?,
        from: LocalDate?,
        to: LocalDate?
    ): GameStatisticsReport {
        val playerInstances = if (gameId != null) {
            instancesRepo.findAllByPlayerIdAndGameId(playerId, gameId)
        } else {
            instancesRepo.findAllByPlayerId(playerId)
        }

        val allBorrowings = borrowingsRepo.findAllByGamePlayerId(playerId)

        val items = playerInstances.groupBy { it.game }.map { (game, copies) ->
            val copyIds = copies.mapNotNull { it.id }.toSet()
            val playsForGame = if (from != null && to != null) {
                playsRepo.findAllByGameIdAndDateOfPlayBetween(game.id!!, from, to)
            } else {
                playsRepo.findAllByGameId(game.id!!)
            }

            val ratings = copies.mapNotNull { it.rating }

            GameCollectionStatsItem(
                gameId = game.id!!,
                gameName = game.name,
                copiesOwned = copies.size,
                averageRating = if (ratings.isEmpty()) null else ratings.average(),
                totalPlays = playsForGame.size,
                totalBorrowings = allBorrowings.count { it.game.id in copyIds }
            )
        }

        return GameStatisticsReport(
            playerId = playerId,
            from = from,
            to = to,
            items = items
        )
    }
}