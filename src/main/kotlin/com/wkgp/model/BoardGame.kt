package com.wkgp.model

import jakarta.persistence.*
import java.time.LocalTime

@Entity
@Table(name = "GRA")
class BoardGame(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column(name = "Nazwa", nullable = false)
    var name: String,

    @Column(name = "Ciezkosc")
    var weight: Double,

    @Column(name = "Min_graczy")
    var minPlayers: Int,

    @Column(name = "Max_graczy")
    var maxPlayers: Int,

    @Column(name = "Czas")
    var time: LocalTime,

    @Column(name = "Gatunek")
    var genre: String,

    @Column(name = "Kooperacja")
    var coop: Boolean,

    @OneToMany(mappedBy = "game", cascade = [CascadeType.ALL], orphanRemoval = true)
    var gameTags: MutableSet<GameTag> = mutableSetOf(),

    @OneToMany(mappedBy = "game", cascade = [CascadeType.ALL], orphanRemoval = true)
    var libraries: MutableSet<Instance> = mutableSetOf()
)