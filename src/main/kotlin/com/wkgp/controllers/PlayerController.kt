package com.wkgp.controllers

import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dto.PlayerResponse
import com.wkgp.dto.UpdateAccountPreferencesRequest
import com.wkgp.model.Player
import com.wkgp.security.UserPrincipal
import com.wkgp.services.PlayerService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/players")
class PlayerController(
    private val playerRepo: PlayerRepository,
    private val playerService: PlayerService
) {
    @GetMapping
    fun findAll(): List<PlayerResponse> = playerRepo.findAll().map { it.toResponse() }

    @GetMapping("/me")
    fun getCurrentPlayer(
        @AuthenticationPrincipal userPrincipal: UserPrincipal
    ): ResponseEntity<PlayerResponse> {
        return playerRepo.findById(userPrincipal.id).orElse(null)
            ?.let { ResponseEntity.ok(it.toResponse()) }
            ?: ResponseEntity.notFound().build()
    }

    @GetMapping("/me/friends")
    fun getMyFriends(
        @AuthenticationPrincipal userPrincipal: UserPrincipal
    ): ResponseEntity<List<PlayerResponse>> {
        val player = playerRepo.findById(userPrincipal.id).orElse(null)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(player.friends.map { it.toResponse() })
    }

    @PostMapping("/me/friends/{friendId}")
    @ResponseStatus(HttpStatus.OK)
    fun addFriend(
        @AuthenticationPrincipal userPrincipal: UserPrincipal,
        @PathVariable friendId: Int
    ) {
        playerService.addFriend(userPrincipal.id, friendId)
    }

    @PatchMapping("/me/preferences")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun updatePreferences(
        @AuthenticationPrincipal userPrincipal: UserPrincipal,
        @RequestBody req: UpdateAccountPreferencesRequest
    ) {
        playerService.updatePreferences(userPrincipal.id, req)
    }

    private fun Player.toResponse() = PlayerResponse(
        id = id!!,
        email = email,
        name = name,
        maxWeight = maxWeight,
        prefTime = prefTime
    )
}