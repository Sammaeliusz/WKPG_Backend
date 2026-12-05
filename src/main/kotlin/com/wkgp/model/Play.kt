package com.wkgp.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalTime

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
    var id: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Gra_Id", nullable = false)
    var game: BoardGame,

    @Column(name = "Czas_rozgrywki")
    var playtime: LocalTime,

    @Column(name = "Data_rozgrywki")
    var dateOfPlay: LocalDate,

    @OneToMany(mappedBy = "play", cascade = [CascadeType.ALL], orphanRemoval = true)
    var scores: MutableList<Score> = mutableListOf()
)