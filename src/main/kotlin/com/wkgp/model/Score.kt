package com.wkgp.model

import jakarta.persistence.*
import java.io.Serializable

@Embeddable
data class ScoreId(
    @Column(name = "Rozgrywka_Id")
    var playId: Int = 0,

    @Column(name = "Gracz_Id")
    var playerId: Int = 0
) : Serializable

@Entity
@Table(name = "GRACZE_ROZGRYWKI")
class Score(
    @EmbeddedId
    var id: ScoreId = ScoreId(),

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("playId")
    @JoinColumn(name = "Rozgrywka_Id")
    var play: Play,

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("playerId")
    @JoinColumn(name = "Gracz_Id")
    var player: Player,

    @Column(name = "Miejsce")
    var place: Int,

    @Column(name = "Punkty")
    var points: Int
)