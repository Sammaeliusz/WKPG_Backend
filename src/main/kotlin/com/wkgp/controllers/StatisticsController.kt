package com.wkgp.controllers

import com.wkgp.dto.GameStatisticsReport
import com.wkgp.dto.PlayStatisticsReport
import com.wkgp.services.StatisticsService
import org.springframework.web.bind.annotation.*
import java.time.LocalDate

@RestController
@RequestMapping("/statistics")
class StatisticsController(
    private val statisticsService: StatisticsService
) {
    @GetMapping("/plays")
    fun playStats(
        @RequestParam(required = false) gameId: Int?,
        @RequestParam from: LocalDate,
        @RequestParam to: LocalDate
    ): PlayStatisticsReport = statisticsService.getPlayStatistics(gameId, from, to)

    @GetMapping("/games")
    fun gameStats(
        @RequestParam playerId: Int,
        @RequestParam(required = false) gameId: Int?,
        @RequestParam(required = false) from: LocalDate?,
        @RequestParam(required = false) to: LocalDate?
    ): GameStatisticsReport = statisticsService.getGameStatistics(playerId, gameId, from, to)
}