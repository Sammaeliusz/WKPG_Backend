package com.wkgp.controllers

import com.wkgp.dataSources.BoardGameRepository
import com.wkgp.dataSources.BorrowingsRepository
import com.wkgp.dataSources.InstancesRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.model.Borrowing
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.sql.Date

/**
 * Borrowings controller
 *
 * @constructor Creates a new BorrowingsController
 * @property playerRepo the player repo
 * @property borrowingsRepo the borrowings repo
 * @property instancesRepo the instances repo
 */
@RestController
@RequestMapping("/borrowings{id}")
class BorrowingsController(
<<<<<<< Updated upstream
    val playerRepository: PlayerRepository,
    val BorrowingsRepository: BorrowingsRepository,
    val InstancesRepository: InstancesRepository,
    val BoardGameRepository: BoardGameRepository
){
    @RequestMapping(value = ["/from_me"])
    fun getBorrowingsFromMe(@PathVariable("id") id: Int): ResponseEntity<List<Borrowing>> {
        val owner = playerRepository.findById(id)?: return ResponseEntity.notFound().build()
        val biblio = InstancesRepository.findAllByPlayer(owner)
        return ResponseEntity.ok(BorrowingsRepository.findBorrowingsByGameIsIn(biblio))
    }
    @RequestMapping(value = ["/to_me"])
    fun getMyBorrowings(@PathVariable("id") id: Int): ResponseEntity<List<Borrowing>> {
        val player = playerRepository.findById(id)?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(BorrowingsRepository.findBorrowingsByBorrowerIs(player))
    }
    @RequestMapping(value = ["/current/{date}"])
    fun getCurrentBorrowings(@PathVariable("id") id: Int,@PathVariable("date") date: Date): ResponseEntity<List<Borrowing>> {
        val player = playerRepository.findById(id) ?: return ResponseEntity.notFound().build()
        val biblio = InstancesRepository.findAllByPlayer(player)
        return ResponseEntity.ok(BorrowingsRepository.findBorrowingsByBorrowDateAfterAndReturnDateBeforeAndBorrowerIsOrGameIsIn(date, date, player, biblio))
    }
=======
    private val playerRepo: PlayerRepository,
    private val borrowingsRepo: BorrowingsRepository,
    private val instancesRepo: InstancesRepository
) {
    /**
     * Returns the borrowings where player borrow to someone
     *
     * @param ownerId the owner id
     * @return the borrowing responses
     */
    @GetMapping("/from/{ownerId}")
    fun getBorrowingsFromOwner(@PathVariable ownerId: Int): List<BorrowingResponse> =
        borrowingsRepo.findAllByGamePlayerId(ownerId).map { it.toResponse() }

    /**
     * Returns the borrowings where players borrow from someone
     *
     * @param borrowerId the borrower id
     * @return the borrowing responses
     */
    @GetMapping("/to/{borrowerId}")
    fun getBorrowingsToPlayer(@PathVariable borrowerId: Int): List<BorrowingResponse> =
        borrowingsRepo.findAllByBorrowerId(borrowerId).map { it.toResponse() }

    /**
     * Returns the active borrowings
     *
     * @param playerId the player id
     * @param date
     * @return the borrowing responses
     */
    @GetMapping("/active")
    fun getActiveBorrowings(
        @RequestParam playerId: Int,
        @RequestParam date: LocalDate
    ): List<BorrowingResponse> =
        borrowingsRepo.findActiveOnDate(playerId, date).map { it.toResponse() }

    /**
     * Creates a new borrowing
     *
     * @param req
     * @return the borrowing response
     * @throws ResponseStatusException
     */
>>>>>>> Stashed changes
    @PostMapping
    fun postBorrowings(@RequestBody request: Borrowing){
        BorrowingsRepository.save(request)
    }

<<<<<<< Updated upstream
=======
    /**
     * Change status of the borrowing to returned
     *
     * @param borrowingId the borrowing id
     * @param returnDate the return date
     * @return the borrowing response entity
     */
    @PatchMapping("/{borrowingId}/return")
    @Transactional
    fun returnBorrowing(
        @PathVariable borrowingId: Int,
        @RequestParam(required = false) returnDate: LocalDate?
    ): ResponseEntity<BorrowingResponse> {
        val borrowing = borrowingsRepo.findById(borrowingId).orElse(null)
            ?: return ResponseEntity.notFound().build()

        borrowing.returnDate = returnDate ?: LocalDate.now()
        borrowing.game.available = true
        instancesRepo.save(borrowing.game)

        return ResponseEntity.ok(borrowingsRepo.save(borrowing).toResponse())
    }

    private fun Borrowing.toResponse() = BorrowingResponse(
        id = id!!,
        instanceId = game.id!!,
        gameName = game.game.name,
        ownerId = game.player.id!!,
        borrowerId = borrower.id!!,
        borrowDate = borrowDate,
        returnDate = returnDate
    )
>>>>>>> Stashed changes
}