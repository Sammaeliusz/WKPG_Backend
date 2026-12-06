package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dataSources.PlaysRepository
import com.wkgp.dto.CreatePlayRequest
import com.wkgp.dto.PlayResponse
import com.wkgp.dto.ScoreResponse
import com.wkgp.model.Play
import com.wkgp.model.Score
import com.wkgp.model.ScoreId
import org.springframework.http.HttpStatus
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

/**
 * Plays controller
 *
 * @constructor Creates a new PlaysController
 * @property playsRepo the plays repo
 * @property boardGameRepo the board game repo
 * @property playerRepo the player repo
 */
@RestController
@RequestMapping("/plays")
class PlaysController(
    private val playsRepo: PlaysRepository,
    private val boardGameRepo: BoardGameRepository,
    private val playerRepo: PlayerRepository
) {
    /**
     * Returns the plays
     *
     * @param gameId the game id
     * @param playerId the player id
     * @return the play responses
     */
    @GetMapping
    fun findPlays(
        @RequestParam(required = false) gameId: Int?,
        @RequestParam(required = false) playerId: Int?
    ): List<PlayResponse> {
        val plays = when {
            gameId != null -> playsRepo.findAllByGameId(gameId)
            playerId != null -> playsRepo.findAllByPlayerId(playerId)
            else -> playsRepo.findAll()
        }
        return plays.map { it.toResponse() }
    }

    /**
     * Adds the play
     *
     * @param req
     * @return the play response
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Transactional
    fun addPlay(@RequestBody req: CreatePlayRequest): PlayResponse {
        val game = boardGameRepo.findById(req.gameId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Game not found") }

        val play = Play(
            game = game,
            playtime = req.playtime,
            dateOfPlay = req.dateOfPlay
        )

        req.scores.forEach { scoreReq ->
            val player = playerRepo.findById(scoreReq.playerId)
                .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Player ${scoreReq.playerId} not found") }

            play.scores.add(
                Score(
                    id = ScoreId(playerId = player.id!!),
                    play = play,
                    player = player,
                    place = scoreReq.place,
                    points = scoreReq.points
                )
            )
        }

        return playsRepo.save(play).toResponse()
    }

    private fun Play.toResponse() = PlayResponse(
        id = id!!,
        gameId = game.id!!,
        gameName = game.name,
        playtime = playtime,
        dateOfPlay = dateOfPlay,
        scores = scores.map {
            ScoreResponse(
                playerId = it.player.id!!,
                playerName = it.player.name,
                place = it.place,
                points = it.points
            )
        }
    )
}