package com.wkgp.model

import jakarta.persistence.*
import java.sql.Time
import java.time.LocalDate

/**
 * Play
 *
 * @constructor Creates a new Play
 * @property id
 * @property game
 * @property playtime
 * @property dateOfPlay the date of play
 * @property scores
 */
@Entity
@Table(name = "ROZGRYWKI")
class Play(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int,
    @ManyToOne(cascade = [(CascadeType.MERGE)])
    @JoinColumn(name = "Gra_id")
    var game: Instance,
    @Column(name = "Czas_rozgrywki")
    var playtime: Time,
    @Column(name = "Data_rozgrywki")
    var dateOfPlay: LocalDate?,
    @OneToMany(cascade = [(CascadeType.MERGE)])
    @JoinColumn("rozgrywka_id")
    var scores: MutableList<Score>,
)
