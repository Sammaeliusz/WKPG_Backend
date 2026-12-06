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
    var id: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Gra_Id", referencedColumnName = "ID", nullable = false)
    var game: Instance,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Wypozyczajacy_Id", referencedColumnName = "ID", nullable = false)
    var borrower: Player,

    @Column(name = "Data_wypozyczenia", nullable = false)
    var borrowDate: LocalDate,

    @Column(name = "Data_zwrotu")
    var returnDate: LocalDate? = null
)