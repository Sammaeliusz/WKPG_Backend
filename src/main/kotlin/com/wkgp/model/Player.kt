package com.wkgp.model

import jakarta.persistence.*
import java.time.LocalTime

/**
 * Player
 *
 * @constructor Creates a new Player
 * @property id
 * @property email
 * @property name
 * @property pin
 * @property maxWeight the max weight
 * @property prefTime the pref time
 * @property friends
 * @property playerTags the player tags
 */
@Entity
@Table(name = "GRACZ")
class Player(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column(name = "Email", unique = true, nullable = false)
    var email: String,

    @Column(name = "Nazwa_gracza", unique = true, nullable = false)
    var name: String,

    @Column(name = "PIN", nullable = false)
    var pin: Int,

    @Column(name = "Max_ciezkosc")
    var maxWeight: Double? = null,

    @Column(name = "Preferowany_czas")
    var prefTime: LocalTime? = null,

    @ManyToMany
    @JoinTable(
        name = "ZNAJOMI",
        joinColumns = [JoinColumn(name = "Gracz1_Id")],
        inverseJoinColumns = [JoinColumn(name = "Gracz2_Id")]
    )
    var friends: MutableSet<Player> = mutableSetOf(),

    @OneToMany(mappedBy = "player", cascade = [CascadeType.ALL], orphanRemoval = true)
    var playerTags: MutableSet<PlayerTag> = mutableSetOf()
)