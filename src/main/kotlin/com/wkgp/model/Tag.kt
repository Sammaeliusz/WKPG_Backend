package com.wkgp.model

import jakarta.persistence.*

@Entity
@Table(name = "TAGI")
class Tag(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int? = null,

    @Column(name = "Zawartosc", unique = true, nullable = false)
    var content: String
)