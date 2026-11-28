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

@RestController
@RequestMapping("/game")
class BoardGamesController(
    val BoardGameRepository : BoardGameRepository,
    val PlayerRepository : PlayerRepository
) {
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
}