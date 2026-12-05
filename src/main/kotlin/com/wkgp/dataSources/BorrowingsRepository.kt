package com.wkgp.dataSources

import com.wkgp.model.Borrowing
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalDate

/**
 * Borrowings repository
 *
 */
@Repository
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
interface BorrowingsRepository : JpaRepository<Borrowing, Int> {
    fun findAllByGamePlayerId(ownerId: Int): List<Borrowing>
    fun findAllByBorrowerId(borrowerId: Int): List<Borrowing>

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

