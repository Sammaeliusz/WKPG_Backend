package com.wkgp.model

import jakarta.persistence.*
import java.time.LocalDate
import java.time.LocalTime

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