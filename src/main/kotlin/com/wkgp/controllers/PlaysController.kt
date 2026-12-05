package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dataSources.PlaysRepository
import com.wkgp.dataSources.ScoresRepository
import com.wkgp.model.BoardGame
import com.wkgp.model.Player
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import com.wkgp.model.Play
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseBody
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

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
    val playerRepo: PlayerRepository,
    val scoresRepo: ScoresRepository,
    val boardGameRepo: BoardGameRepository,
    val playsRepo: PlaysRepository
) {
<<<<<<< Updated upstream
    @RequestMapping("/findByGame/{game_id}")
    fun findPlaysByGame(@PathVariable game_id: Int): List<Play> {
        val tmpGame = boardGameRepo.findById(game_id) ?: return emptyList()
        return playsRepo.findAllByGame(tmpGame)
    }

    @RequestMapping("/findByPlayer/{name}")
    fun findPlaysByPlayer(@PathVariable name: String): List<Play> {
        val tmpPlayer = playerRepo.findByName(name) ?: return emptyList()
        val tmpScores = scoresRepo.findAllByPlayer(tmpPlayer)
        return playsRepo.findAllByScores(tmpScores)
=======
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
>>>>>>> Stashed changes
    }

    /**
     * Adds the play
     *
     * @param req
     * @return the play response
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @RequestMapping("/addPlay")
    fun addPlay(@RequestBody plays: Play){
        playsRepo.save(plays)
    }
}
