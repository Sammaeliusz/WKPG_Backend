package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.BoardGameSpecifications
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dto.BoardGameResponse
import com.wkgp.model.BoardGame
import com.wkgp.model.PlayerTag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.time.LocalTime

@RestController
@RequestMapping("/games")
class BoardGamesController(
    private val boardGameRepo: BoardGameRepository,
    private val playerRepo: PlayerRepository
) {
    @GetMapping
    fun searchGames(
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false) ownerNames: List<String>?,
        @RequestParam(required = false) playerId: Int?,
        @RequestParam(required = false) coop: Boolean?,
        @RequestParam(required = false) genre: String?,
        @RequestParam(required = false) excludeGenre: String?,
        @RequestParam(required = false) minPlayers: Int?,
        @RequestParam(required = false) maxPlayers: Int?,
        @RequestParam(required = false) maxWeight: Double?,
        @RequestParam(required = false) maxTime: LocalTime?,
        @RequestParam(required = false) tags: List<String>?,
        @RequestParam(required = false) excludeTags: List<String>?
    ): List<BoardGameResponse> {
        val player = playerId?.let { playerRepo.findById(it).orElse(null) }

        val effectiveMaxWeight = maxWeight ?: player?.maxWeight
        val effectiveMaxTime = maxTime ?: player?.prefTime

        val (liked, unliked) = player?.playerTags?.partition { it.like }
            ?: (emptyList<PlayerTag>() to emptyList())

        val likedTags = liked.map { it.tag.content }.toSet()
        val unlikedTags = unliked.map { it.tag.content }.toSet()

        val spec = BoardGameSpecifications.filterGames(
            name = name,
            ownerNames = ownerNames,
            coop = coop,
            genre = genre,
            excludeGenre = excludeGenre,
            minPlayers = minPlayers,
            maxPlayers = maxPlayers,
            maxWeight = effectiveMaxWeight,
            maxTime = effectiveMaxTime,
            filterTags = tags,
            excludeTags = excludeTags,
            likedTags = likedTags,
            unlikedTags = unlikedTags
        )

        return boardGameRepo.findAll(spec).map { it.toResponse() }
    }

    @GetMapping("/all")
    fun getAllGames(): List<BoardGameResponse> {
        return boardGameRepo.findAll().map { it.toResponse() }
    }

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
        tags = gameTags.map { it.tag.content }.distinct(),
        owners = libraries.mapNotNull { it.player?.name }.distinct()
    )
}