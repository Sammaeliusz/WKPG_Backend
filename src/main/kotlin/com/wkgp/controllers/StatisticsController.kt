package com.wkgp.controllers

import com.wkgp.dto.GameStatisticsReport
import com.wkgp.dto.PlayStatisticsReport
import com.wkgp.services.StatisticsService
import org.springframework.web.bind.annotation.*
import java.time.LocalDate

/**
 * Statistics controller
 *
 * @constructor Creates a new StatisticsController
 * @property statisticsService the statistics service
 */
@RestController
@RequestMapping("/statistics")
class StatisticsController(
    private val statisticsService: StatisticsService
) {
    /**
     * Plays statistics
     *
     * @param gameId the game id
     * @param from
     * @param to
     * @return the plays statistics report
     */
    @GetMapping("/plays")
    fun playStats(
        @RequestParam(required = false) gameId: Int?,
        @RequestParam from: LocalDate,
        @RequestParam to: LocalDate
    ): PlayStatisticsReport = statisticsService.getPlayStatistics(gameId, from, to)

    /**
     * Game statistics
     *
     * @param playerId the player id
     * @param gameId the game id
     * @param from
     * @param to
     * @return the games statistics report
     */
    @GetMapping("/games")
    fun gameStats(
        @RequestParam playerId: Int,
        @RequestParam(required = false) gameId: Int?,
        @RequestParam(required = false) from: LocalDate?,
        @RequestParam(required = false) to: LocalDate?
    ): GameStatisticsReport = statisticsService.getGameStatistics(playerId, gameId, from, to)
}