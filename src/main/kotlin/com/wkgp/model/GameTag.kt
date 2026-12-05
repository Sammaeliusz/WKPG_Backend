package com.wkgp.model

import jakarta.persistence.*

/**
 * Game tag
 *
 * @constructor Creates a new GameTag
 * @property id
 * @property game
 * @property tag
 * @property instance
 */
@Entity
@Table(name = "TAG_GRY")
class GameTag(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Gra_Id")
    var game: BoardGame? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Tag_Id", nullable = false)
    var tag: Tag,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Instancja_Id")
    var instance: Instance? = null
)