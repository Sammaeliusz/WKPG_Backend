package com.wkgp.services

import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dataSources.TagRepository
import com.wkgp.dto.UpdateAccountPreferencesRequest
import com.wkgp.model.PlayerTag
import com.wkgp.model.PlayerTagId
import com.wkgp.model.Tag
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

/**
 * Player service
 *
 * @constructor Creates a new PlayerService
 * @property playerRepo the player repo
 * @property tagRepo the tag repo
 */
@Service
class PlayerService(
    private val playerRepo: PlayerRepository,
    private val tagRepo: TagRepository
) {
    /**
     * Sets the preferences
     *
     * @param playerId the player id
     * @param req
     */
    @Transactional
    fun updatePreferences(playerId: Int, req: UpdateAccountPreferencesRequest) {
        val player = playerRepo.findById(playerId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found") }

        req.maxWeight?.let { player.maxWeight = it }
        req.prefTime?.let { player.prefTime = it }

        for (pref in req.tagPreferences) {
            val cleanName = pref.tag.trim()
            if (cleanName.isEmpty()) continue

            val tag = tagRepo.findByContentIgnoreCase(cleanName)
                ?: tagRepo.save(Tag(content = cleanName))

            val existing = player.playerTags.find { it.tag.id == tag.id }
            if (existing != null) {
                existing.like = pref.like
            } else {
                player.playerTags.add(
                    PlayerTag(
                        id = PlayerTagId(playerId = player.id!!, tagId = tag.id!!),
                        player = player,
                        tag = tag,
                        like = pref.like
                    )
                )
            }
        }
        playerRepo.save(player)
    }

    /**
     * Adds the friend
     *
     * @param playerId the player id
     * @param friendId the friend id
     * @throws ResponseStatusException
     */
    @Transactional
    fun addFriend(playerId: Int, friendId: Int) {
        if (playerId == friendId) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot add yourself as a friend")
        }
        val player = playerRepo.findById(playerId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found") }
        val friend = playerRepo.findById(friendId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Friend not found") }

        player.friends.add(friend)
        playerRepo.save(player)
    }
}