package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dto.BoardGameResponse
import com.wkgp.model.BoardGame
import com.wkgp.model.PlayerTag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalTime

/**
 * Board games controller
 *
 * @constructor Creates a new BoardGamesController
 * @property boardGameRepo the board game repo
 * @property playerRepo the player repo
 */
@RestController
@RequestMapping("/games")
class BoardGamesController(
    private val boardGameRepo: BoardGameRepository,
    private val playerRepo: PlayerRepository
) {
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

        val effectiveMaxWeight = maxWeight ?: player?.maxWeight
        val effectiveMaxTime = maxTime ?: player?.prefTime

        val (liked, unliked) = player?.playerTags?.partition { it.like }
            ?: (emptyList<PlayerTag>() to emptyList())

        val likedTags = liked.map { it.tag }.toSet()
        val unlikedTags = unliked.map { it.tag }.toSet()
        val libraries = ownerIds?.toSet().orEmpty()

        return boardGameRepo.searchGames(
            applyLibraries = libraries.isNotEmpty(),
            ownerIds = libraries,
            coop = coop,
            genre = genre,
            minPlayers = minPlayers,
            maxPlayers = maxPlayers,
            maxWeight = effectiveMaxWeight,
            maxTime = effectiveMaxTime,
            hasLiked = likedTags.isNotEmpty(),
            likedTags = likedTags,
            hasUnliked = unlikedTags.isNotEmpty(),
            unlikedTags = unlikedTags
        ).map { it.toResponse() }
    }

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
}