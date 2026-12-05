package com.wkgp.model

import jakarta.persistence.*
import java.sql.Time

/**
 * Board game
 *
 * @constructor Creates a new BoardGame
 * @property id
 * @property name
 * @property weight
 * @property minPlayers the min players
 * @property maxPlayers the max players
 * @property time
 * @property genre
 * @property coop
 * @property gameTags the game tags
 */
@Entity
@Table(name = "GRA")
class BoardGame(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int,
    @Column(name = "Nazwa")
    var name: String,
    @Column(name = "Ciezkosc")
    var weight: Double,
    @Column(name = "Min_graczy")
    var minPlayers: Int,
    @Column(name = "Max_graczy")
    var maxPlayers: Int,
    @Column(name = "Czas")
    var time: Time,
    @Column(name = "Gatunek")
    var genre: String,
    @Column(name = "Kooperacja")
    var coop: Boolean,
    @ManyToMany(cascade = [(CascadeType.MERGE)])
    @JoinTable(
        name = "TAG_GRY",
        joinColumns = [(JoinColumn(name = "Gra_Id"))],
        inverseJoinColumns = [(JoinColumn(name = "Tag_Id"))]
    )
    var gameTags: MutableSet<Tag>?
)
