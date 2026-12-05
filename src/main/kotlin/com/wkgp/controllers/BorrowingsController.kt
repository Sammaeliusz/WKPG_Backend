package com.wkgp.controllers

import com.wkgp.dataSources.BorrowingsRepository
import com.wkgp.dataSources.InstancesRepository
import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dto.BorrowingResponse
import com.wkgp.dto.CreateBorrowingRequest
import com.wkgp.model.Borrowing
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.transaction.annotation.Transactional
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException
import java.time.LocalDate

/**
 * Borrowings controller
 *
 * @constructor Creates a new BorrowingsController
 * @property playerRepo the player repo
 * @property borrowingsRepo the borrowings repo
 * @property instancesRepo the instances repo
 */
@RestController
@RequestMapping("/borrowings")
class BorrowingsController(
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
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Transactional
    fun createBorrowing(@RequestBody req: CreateBorrowingRequest): BorrowingResponse {
        if (req.returnDate != null && req.returnDate.isBefore(req.borrowDate)) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "Return date cannot be before borrow date")
        }

        val instance = instancesRepo.findById(req.instanceId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Game instance not found") }

        if (!instance.available) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Game instance is currently unavailable")
        }

        val borrower = playerRepo.findById(req.borrowerId)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Borrower not found") }

        instance.available = false
        instancesRepo.save(instance)

        val saved = borrowingsRepo.save(
            Borrowing(
                game = instance,
                borrower = borrower,
                borrowDate = req.borrowDate,
                returnDate = req.returnDate
            )
        )
        return saved.toResponse()
    }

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

    /**
     * Change status of the borrowing to returned
     *
     * @param borrowingId the borrowing id
     * @param returnDate the return date
     * @return the borrowing response entity
     */


    private fun Borrowing.toResponse() = BorrowingResponse(
        id = id!!,
        instanceId = game.id!!,
        gameName = game.game.name,
        ownerId = game.player.id!!,
        borrowerId = borrower.id!!,
        borrowDate = borrowDate,
        returnDate = returnDate
    )
}