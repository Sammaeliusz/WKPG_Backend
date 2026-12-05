package com.wkgp.dataSources

import com.wkgp.model.Borrowing
import com.wkgp.model.Instance
import com.wkgp.model.Player
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository
import java.sql.Date

/**
 * Borrowings repository
 *
 */
@Repository
<<<<<<< Updated upstream
interface BorrowingsRepository : CrudRepository<Borrowing, Long> {
    fun findBorrowingsByBorrowerIs(borrower: Player): MutableList<Borrowing>
    fun findBorrowingsByGameIsIn(game: MutableList<Instance>): MutableList<Borrowing>
    fun findBorrowingsByBorrowDateAfterAndReturnDateBeforeAndBorrowerIsOrGameIsIn(
        borrowDate: Date, returnDate: Date, borrower: Player, game: MutableCollection<Instance>
    ): MutableList<Borrowing>
}
=======
interface BorrowingsRepository : JpaRepository<Borrowing, Int> {
    /**
     * Returns all borrowings by game player ids
     *
     * @param ownerId the owner id
     * @return the borrowings
     */
    fun findAllByGamePlayerId(ownerId: Int): List<Borrowing>

    /**
     * Returns all borrowings by borrower ids
     *
     * @param borrowerId the borrower id
     * @return the borrowings
     */
    fun findAllByBorrowerId(borrowerId: Int): List<Borrowing>

    /**
     * Returns active borrowings
     *
     * @param playerId the player id
     * @param date
     * @return the borrowings
     */
    @Query(
        """
        SELECT b FROM Borrowing b
        WHERE (b.borrower.id = :playerId OR b.game.player.id = :playerId)
          AND b.borrowDate <= :date
          AND (b.returnDate IS NULL OR b.returnDate >= :date)
        """
    )
    fun findActiveOnDate(
        @Param("playerId") playerId: Int,
        @Param("date") date: LocalDate
    ): List<Borrowing>
}
>>>>>>> Stashed changes
