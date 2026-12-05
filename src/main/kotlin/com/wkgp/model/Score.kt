package com.wkgp.model

import jakarta.persistence.*
<<<<<<< Updated upstream
=======
import java.io.Serializable

/**
 * Score id
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new ScoreId
 * @property playId the play id
 * @property playerId the player id
 */
@Embeddable
data class ScoreId(
    @Column(name = "Rozgrywka_Id")
    var playId: Int = 0,

    @Column(name = "Gracz_Id")
    var playerId: Int = 0
) : Serializable
>>>>>>> Stashed changes

/**
 * Score
 *
 * @constructor Creates a new Score
 * @property id
 * @property play
 * @property player
 * @property place
 * @property points
 */
@Entity
@Table(name = "gracze_rozgrywki")
class Score(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int,
    @ManyToOne
    @JoinColumn(name = "gracz_id")
    var player: Player,
    @Column(name = "Miejsce")
    var place: Int,
    @Column(name = "Punkty")
    var points: Int
)
