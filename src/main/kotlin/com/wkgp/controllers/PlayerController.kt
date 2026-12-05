package com.wkgp.controllers

import com.wkgp.dataSources.PlayerRepository
import com.wkgp.model.Player
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

/**
 * Player controller
 *
 * @constructor Creates a new PlayerController
 * @property playerRepo the player repo
 * @property playerService the player service
 */
@RestController
@RequestMapping("/player")
class PlayerController(
    val playerRepo: PlayerRepository
) {
<<<<<<< Updated upstream
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @RequestMapping("/addPlayer")
    fun addPlayer(@RequestBody player: Player) {
        playerRepo.save(player)
    }
    @RequestMapping("/all")
    fun findAll(): List<String>{
        return playerRepo.findAll().map { it.name }
    };
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    fun login(login: String, PIN: String): Int? {
        val player = playerRepo.findByEmailIsLikeIgnoreCaseAndPin(login, PIN.toInt())
        return player?.id
    }
    @RequestMapping("{id:[0-9]+}/friends")
    fun friends(@PathVariable id: Int): MutableSet<Player>? {
        val yo = playerRepo.findById(id)
        return yo?.friends
    }
    @RequestMapping("{id:[0-9]+}/AddFriend{fid:[0-9]+}")
    fun addFriend(@PathVariable id: Int, @PathVariable fid: Int){
        val player = playerRepo.findById(id)
        val friend = playerRepo.findById(fid)
        if (friend != null) {
            player?.friends?.add(friend)
        }
    }
}
=======
    /**
     * Returns all players
     *
     * @return the player responses
     */
    @GetMapping
    fun findAll(): List<PlayerResponse> = playerRepo.findAll().map { it.toResponse() }

    /**
     * Returns friends of the player
     *
     * @param playerId the player id
     * @return the response entity
     */
    @GetMapping("/me/friends")
    fun getMyFriends(@AuthenticationPrincipal playerId: Int): ResponseEntity<List<PlayerResponse>> {
        val player = playerRepo.findById(playerId).orElse(null)
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(player.friends.map { it.toResponse() })
    }

    /**
     * Adds the friend
     *
     * @param playerId the player id
     * @param friendId the friend id
     */
    @PostMapping("/me/friends/{friendId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun addFriend(
        @AuthenticationPrincipal playerId: Int,
        @PathVariable friendId: Int
    ) = playerService.addFriend(playerId, friendId)

    /**
     * Sets the preferences of the player
     *
     * @param playerId the player id
     * @param req
     */
    @PatchMapping("/me/preferences")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun updatePreferences(
        @AuthenticationPrincipal playerId: Int,
        @RequestBody req: UpdateAccountPreferencesRequest
    ) = playerService.updatePreferences(playerId, req)

    /**
     * Returns the current player
     *
     * @param playerId the player id
     * @return the response entity
     */
    @GetMapping("/me")
    fun getCurrentPlayer(@AuthenticationPrincipal playerId: Int): ResponseEntity<PlayerResponse> =
        playerRepo.findById(playerId).orElse(null)
            ?.let { ResponseEntity.ok(it.toResponse()) }
            ?: ResponseEntity.notFound().build()

    private fun Player.toResponse() = PlayerResponse(
        id = id!!,
        email = email,
        name = name,
        maxWeight = maxWeight,
        prefTime = prefTime
    )
}
>>>>>>> Stashed changes
