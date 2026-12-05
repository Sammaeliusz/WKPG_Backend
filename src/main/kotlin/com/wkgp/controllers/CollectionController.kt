package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.InstancesRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.model.Instance
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * Collection controller
 *
 * @constructor Creates a new CollectionController
 * @property collectionService the collection service
 * @property instanceRepo the instance repo
 */
@RestController
@RequestMapping("/collection{id:[0-9]+}")
class CollectionController(
    val instanceRepo: InstancesRepository,
    val boardGameRepo: BoardGameRepository,
    val playerRepo: PlayerRepository
) {
<<<<<<< Updated upstream

    @RequestMapping("/all")
    fun findAll(@PathVariable id: Int): MutableList<Instance>?{
        val player = playerRepo.findById(id) ?: return null
        return instanceRepo.findAllByPlayer(player)
    }


    @RequestMapping("/game/Id{gameId:[0-9]+}")
    fun findId(@PathVariable id: Int, @PathVariable gameId: Long): Instance? {
        val player = playerRepo.findById(id) ?: return null
        return instanceRepo.findAllByPlayerAndId(player, gameId)
    }


    @RequestMapping("/game/{name}")
    fun findName(@PathVariable id: Int, @PathVariable name: String): MutableList<Instance>? {
        val tmpGame = boardGameRepo.findByName(name) ?: return null
        val player = playerRepo.findById(id) ?: return null
        return instanceRepo.findAllByPlayerAndGame(player, tmpGame)
    }

    @RequestMapping("/avaliable")
    fun findAval(@PathVariable id: Int) = instanceRepo.findAllByPlayerAndAvailable(playerRepo.findById(id), true)

    @RequestMapping("/unavaliable")
    fun findUnaval(@PathVariable id: Int) = instanceRepo.findAllByPlayerAndAvailable(playerRepo.findById(id), false)

    @RequestMapping("/Game{game_id:[0-9]+}/addRate{rate}")
    fun addRate(@PathVariable id:Int, @PathVariable game_id:Long, @PathVariable rate: Double){
        val player = playerRepo.findById(id)
        if(player != null) {
            instanceRepo.findAllByPlayerAndId(player, game_id).rating = rate
=======
    /**
     * Adds new game to the collection of the player
     *
     * @param playerId the player id
     * @param req
     * @return the instance response
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun addToCollection(
        @AuthenticationPrincipal playerId: Int,
        @RequestBody req: AddGameToCollectionRequest
    ): InstanceResponse = collectionService.addGameInstance(playerId, req)

    /**
     * Returns the collections of the player
     *
     * @param playerId the player id
     * @param available
     * @return the instance responses
     */
    @GetMapping
    fun getMyCollection(
        @AuthenticationPrincipal playerId: Int,
        @RequestParam(required = false) available: Boolean?
    ): List<InstanceResponse> {
        val instances = if (available != null) {
            instanceRepo.findAllByPlayerIdAndAvailable(playerId, available)
        } else {
            instanceRepo.findAllByPlayerId(playerId)
>>>>>>> Stashed changes
        }
    }

<<<<<<< Updated upstream
}
=======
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
        @AuthenticationPrincipal playerId: Int,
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
>>>>>>> Stashed changes
