package com.wkgp.controllers

import com.wkgp.dataSources.InstancesRepository
import com.wkgp.dto.AddGameToCollectionRequest
import com.wkgp.dto.InstanceResponse
import com.wkgp.model.Instance
import com.wkgp.security.UserPrincipal
import com.wkgp.services.CollectionService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*
import java.security.Principal

/**
 * Collection controller
 *
 * @constructor Creates a new CollectionController
 * @property collectionService the collection service
 * @property instanceRepo the instance repo
 */
@RestController
@RequestMapping("/collection")
class CollectionController(
    private val collectionService: CollectionService,
    private val instanceRepo: InstancesRepository
) {

    /**
     * Adds new game to the collection of the player
     *
     * @param playerId the player id
     * @param req
     * @return the instance response
     * @param principal
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun addToCollection(
        @AuthenticationPrincipal principal: UserPrincipal,
        @RequestBody req: AddGameToCollectionRequest
    ): InstanceResponse = collectionService.addGameInstance(principal.id, req)

    /**
     * Returns the collections of the player
     *
     * @param playerId the player id
     * @param available
     * @return the instance responses
     * @param principal
     */
    @GetMapping
    fun getMyCollection(
        @AuthenticationPrincipal principal: UserPrincipal,
        @RequestParam(required = false) available: Boolean?
    ): List<InstanceResponse> {
        val playerId = principal.id
        val instances = if (available != null) {
            instanceRepo.findAllByPlayerIdAndAvailable(playerId, available)
        } else {
            instanceRepo.findAllByPlayerId(playerId)
        }
        return instances.map { it.toResponse() }
    }

    /**
     * Return all collections
     *
     * @return the response entities
     */
    @RequestMapping("/all")
    @ResponseStatus(HttpStatus.OK)
    fun getAll(): List<InstanceResponse>  = instanceRepo.findAll().map { it.toResponse() }

    /**
     * Sets the rating of the game
     *
     * @param playerId the player id
     * @param instanceId the instance id
     * @param rating
     * @return the response entity
     */
    @PatchMapping("/{instanceId}/rating")
    @Transactional
    fun updateRating(
        @AuthenticationPrincipal(expression = "id") playerId: Int,
        @PathVariable instanceId: Int,
        @RequestParam rating: Int
    ): ResponseEntity<InstanceResponse> {
        val instance = instanceRepo.findByIdAndPlayerId(instanceId, playerId)
            ?: return ResponseEntity.notFound().build()
        instance.rating = rating
        return ResponseEntity.ok(instanceRepo.save(instance).toResponse())
    }

    /**
     * Returns the instance
     *
     * @param playerId the player id
     * @param instanceId the instance id
     * @return the response entity
     */
    @GetMapping("/{playerId}/{instanceId}")
    fun getInstance(
        @PathVariable playerId: Int,
        @PathVariable instanceId: Int
    ): ResponseEntity<InstanceResponse> =
        instanceRepo.findByIdAndPlayerId(instanceId, playerId)
            ?.let { ResponseEntity.ok(it.toResponse()) }
            ?: ResponseEntity.notFound().build()

    private fun Instance.toResponse() = InstanceResponse(
        id = id!!,
        ownerId = player.id!!,
        gameId = game.id!!,
        gameName = game.name,
        available = available,
        rating = rating,
        tags = instanceTags.map { it.tag.content }.distinct()
    )
}
