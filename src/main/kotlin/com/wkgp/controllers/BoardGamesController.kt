package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.model.BoardGame
import com.wkgp.model.PlayerTag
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
    fun findAll(): MutableList<BoardGame> = BoardGameRepository.findAll() as MutableList<BoardGame>
    @RequestMapping("/{name}")
    fun findByName(@PathVariable name: String): BoardGame? = BoardGameRepository.findByName(name)
    @RequestMapping("/coops")
    fun findAllCoop():List<BoardGame> = BoardGameRepository.findAllByCoop(true)
    @RequestMapping("/notcoops")
    fun findAllNotCoop():List<BoardGame> = BoardGameRepository.findAllByCoop(false)
    @RequestMapping("/weight/{min}|{max}")
    fun findAllWeight(@PathVariable("min") min: Double,@PathVariable("max") max: Double): List<BoardGame>? =
        BoardGameRepository.findAllByWeightBetween(min, max)
    @RequestMapping("/time/{min}|{max}")
    fun findAlltime(@PathVariable("min") min: Time, @PathVariable("max") max: Time): List<BoardGame>? =
        BoardGameRepository.findAllByTimeBetween(min, max)
    @RequestMapping("/liked{p_id}")
    fun findLiked(@PathVariable p_id:Int) : List<BoardGame>?{
        val player = PlayerRepository.findById(p_id)
        var likedTags  : MutableSet<PlayerTag> = mutableSetOf()
        var unlikedTags  : MutableSet<PlayerTag> = mutableSetOf()
        player?.playerTags?.forEach {
            if(it.like){
                likedTags.add(it)
            }else{
                unlikedTags.add(it)
            }
        }
        return BoardGameRepository.findAllByGameTagsAndGameTagsNot(likedTags, unlikedTags)
    }
}