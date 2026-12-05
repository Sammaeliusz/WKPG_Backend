package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.model.BoardGame
import com.wkgp.model.PlayerTag
import com.wkgp.model.Tag
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.sql.Time

/**
 * Board games controller
 *
 * @constructor Creates a new BoardGamesController
 * @property boardGameRepo the board game repo
 * @property playerRepo the player repo
 */
@RestController
@RequestMapping("/game")
class BoardGamesController(
    val BoardGameRepository : BoardGameRepository,
    val PlayerRepository : PlayerRepository
) {
<<<<<<< Updated upstream
    @RequestMapping("/all")
    fun findAll(): Iterable<BoardGame> = BoardGameRepository.findAll()
    @RequestMapping("/{name}")
    fun findByName(@PathVariable name: String): BoardGame? = BoardGameRepository.findByName(name)
    @RequestMapping("/coops")
    fun findAllCoop():List<BoardGame> = BoardGameRepository.findAllByCoop(true)
    @RequestMapping("/notcoops")
    fun findAllNotCoop():List<BoardGame> = BoardGameRepository.findAllByCoop(false)
    @RequestMapping("/weight/{min}/{max}")
    fun findAllWeight(@PathVariable("min") min: Double,@PathVariable("max") max: Double): List<BoardGame>? =
        BoardGameRepository.findAllByWeightBetween(min, max)
    @RequestMapping("/time/{min}/{max}")
    fun findAlltime(@PathVariable("min") min: Time, @PathVariable("max") max: Time): List<BoardGame>? =
        BoardGameRepository.findAllByTimeBetween(min, max)
    @RequestMapping("/liked{p_id}")
    fun findLiked(@PathVariable p_id: Int): List<BoardGame> {
        val player = PlayerRepository.findById(p_id) ?: return emptyList()
=======
    /**
     * Filters the games
     *
     * @param ownerIds the owner ids
     * @param playerId the player id
     * @param coop
     * @param genre
     * @param minPlayers the min players
     * @param maxPlayers the max players
     * @param maxWeight the max weight
     * @param maxTime the max time
     * @return Compatible board game responses
     */
    @GetMapping
    fun searchGames(
        @RequestParam(required = false) ownerIds: List<Int>?,
        @RequestParam(required = false) playerId: Int?,
        @RequestParam(required = false) coop: Boolean?,
        @RequestParam(required = false) genre: String?,
        @RequestParam(required = false) minPlayers: Int?,
        @RequestParam(required = false) maxPlayers: Int?,
        @RequestParam(required = false) maxWeight: Double?,
        @RequestParam(required = false) maxTime: LocalTime?
    ): List<BoardGameResponse> {
        val player = playerId?.let { playerRepo.findById(it).orElse(null) }
>>>>>>> Stashed changes

        val likedTags = mutableSetOf<Tag>()
        val unlikedTags = mutableSetOf<Tag>()

        player.playerTags?.forEach { pref ->
            if (pref.like) {
                likedTags.add(pref.tag)
            } else {
                unlikedTags.add(pref.tag)
            }
        }

        if (likedTags.isEmpty()) {
            return emptyList()
        }
        if (unlikedTags.isEmpty()) {
            return emptyList()
        }
        return BoardGameRepository.findLikedGames(
            likedTags = likedTags,
            hasLiked = likedTags.isNotEmpty(),
            unlikedTags = unlikedTags,
            hasUnliked = unlikedTags.isNotEmpty()
        )
    }
<<<<<<< Updated upstream
=======

    /**
     * Returns the board game by name
     *
     * @param name
     * @return the board game response entity
     */
    @GetMapping("/{name}")
    fun findByName(@PathVariable name: String): ResponseEntity<BoardGameResponse> =
        boardGameRepo.findByNameIgnoreCase(name)
            ?.let { ResponseEntity.ok(it.toResponse()) }
            ?: ResponseEntity.notFound().build()

    private fun BoardGame.toResponse() = BoardGameResponse(
        id = id!!,
        name = name,
        weight = weight,
        minPlayers = minPlayers,
        maxPlayers = maxPlayers,
        time = time,
        genre = genre,
        coop = coop,
        tags = gameTags.map { it.tag.content }.distinct()
    )
>>>>>>> Stashed changes
}