package com.wkgp.model

import jakarta.persistence.*

/**
 * Tag
 *
 * @constructor Creates a new Tag
 * @property id
 * @property content
 */
@Entity
@Table(name = "TAGI")
class Tag(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int,
    @Column("Zawartosc")
    var content: String,
)
