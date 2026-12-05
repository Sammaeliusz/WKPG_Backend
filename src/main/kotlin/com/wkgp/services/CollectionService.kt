package com.wkgp.services

import com.wkgp.dataSources.*
import com.wkgp.dto.AddGameToCollectionRequest
import com.wkgp.dto.InstanceResponse
import com.wkgp.model.BoardGame
import com.wkgp.model.GameTag
import com.wkgp.model.Instance
import com.wkgp.model.Tag
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.server.ResponseStatusException

/**
 * Collection service
 *
 * @constructor Creates a new CollectionService
 * @property playerRepo the player repo
 * @property boardGameRepo the board game repo
 * @property instanceRepo the instance repo
 * @property tagRepo the tag repo
 * @property gameTagRepo the game tag repo
 */
@Service
class CollectionService(
    private val playerRepo: PlayerRepository,
    private val boardGameRepo: BoardGameRepository,
    private val instanceRepo: InstancesRepository,
    private val tagRepo: TagRepository,
    private val gameTagRepo: GameTagRepository
) {
    /**
     * Adds the game instance
     *
     * @param playerId the player id
     * @param req
     * @return the instance response
     */
    @Transactional
    fun addGameInstance(playerId: Int, req: AddGameToCollectionRequest): InstanceResponse {
        val player = playerRepo.findById(playerId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Player not found") }

        val game = boardGameRepo.findByNameIgnoreCase(req.name.trim())
            ?: boardGameRepo.save(
                BoardGame(
                    name = req.name.trim(),
                    weight = req.weight,
                    minPlayers = req.minPlayers,
                    maxPlayers = req.maxPlayers,
                    time = req.time,
                    genre = req.genre,
                    coop = req.coop
                )
            )

        val instance = instanceRepo.save(
            Instance(
                player = player,
                game = game,
                available = true,
                rating = req.rating
            )
        )

        val attachedTagNames = mutableListOf<String>()
        req.tags.map { it.trim() }
            .filter { it.isNotEmpty() }
            .distinctBy { it.lowercase() }
            .forEach { tagName ->
                val tag = tagRepo.findByContentIgnoreCase(tagName)
                    ?: tagRepo.save(Tag(content = tagName))

                val gameTag = GameTag(
                    game = game,
                    tag = tag,
                    instance = instance
                )
                gameTagRepo.save(gameTag)
                instance.instanceTags.add(gameTag)
                attachedTagNames.add(tag.content)
            }

        return InstanceResponse(
            id = instance.id!!,
            ownerId = player.id!!,
            gameId = game.id!!,
            gameName = game.name,
            available = instance.available,
            rating = instance.rating,
            tags = attachedTagNames
        )
    }
}