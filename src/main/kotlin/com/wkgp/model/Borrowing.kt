package com.wkgp.model

import jakarta.persistence.*
import java.time.LocalDate

/**
 * Borrowing
 *
 * @constructor Creates a new Borrowing
 * @property id
 * @property game
 * @property borrower
 * @property borrowDate the borrow date
 * @property returnDate the return date
 */
@Entity
@Table(name = "WYPOZYCZENIA")
class Borrowing(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int,
    @ManyToOne
    @JoinColumn(name = "GRA_ID", referencedColumnName = "ID")
    var game: Instance,
    @ManyToOne
    @JoinColumn(name = "Wypozyczajacy_ID", referencedColumnName = "ID")
    var borrower: Player,
    @Column(name = "Data_wypozyczenia")
    var borrowDate: LocalDate?,
    @Column(name = "Data_zwrotu")
    var returnDate: LocalDate?
)
