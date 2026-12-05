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

@RestController
@RequestMapping("/collection")
class CollectionController(
    private val collectionService: CollectionService,
    private val instanceRepo: InstancesRepository
) {
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun addToCollection(
        @AuthenticationPrincipal principal: UserPrincipal,
        @RequestBody req: AddGameToCollectionRequest
    ): InstanceResponse = collectionService.addGameInstance(principal.id, req)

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

    @PatchMapping("/{instanceId}/rating")
    @Transactional
    fun updateRating(
        @AuthenticationPrincipal playerId: Int,
        @PathVariable instanceId: Int,
        @RequestParam rating: Int
    ): ResponseEntity<InstanceResponse> {
        val instance = instanceRepo.findByIdAndPlayerId(instanceId, playerId)
            ?: return ResponseEntity.notFound().build()
        instance.rating = rating
        return ResponseEntity.ok(instanceRepo.save(instance).toResponse())
    }

    @GetMapping("/{playerId}/collection/{instanceId}")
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