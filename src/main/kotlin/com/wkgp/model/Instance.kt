package com.wkgp.model

import jakarta.persistence.*

/**
 * Instance
 *
 * @constructor Creates a new Instance
 * @property id
 * @property player
 * @property game
 * @property available
 * @property rating
 * @property instanceTags the instance tags
 */
@Entity
@Table(name = "KOLEKCJA")
class Instance(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Wlasciciel_Id", referencedColumnName = "ID", nullable = false)
    var player: Player,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Gra_Id", referencedColumnName = "ID", nullable = false)
    var game: BoardGame,

    @Column(name = "Dostepna", nullable = false)
    var available: Boolean = true,

    @Column(name = "Ocena")
    var rating: Int? = null,

    @OneToMany(mappedBy = "instance", cascade = [CascadeType.ALL], orphanRemoval = true)
    var instanceTags: MutableSet<GameTag> = mutableSetOf()
)