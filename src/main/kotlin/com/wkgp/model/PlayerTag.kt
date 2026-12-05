package com.wkgp.model

import jakarta.persistence.*
<<<<<<< Updated upstream
=======
import java.io.Serializable

/**
 * Player tag id
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new PlayerTagId
 * @property playerId the player id
 * @property tagId the tag id
 */
@Embeddable
data class PlayerTagId(
    @Column(name = "Gracz_Id")
    var playerId: Int = 0,

    @Column(name = "Tag_Id")
    var tagId: Int = 0
) : Serializable
>>>>>>> Stashed changes

/**
 * Player tag
 *
 * @constructor Creates a new PlayerTag
 * @property id
 * @property player
 * @property tag
 * @property like
 */
@Entity
@Table(name = "tag_gracze")
class PlayerTag(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Int,
    @ManyToOne
    @JoinColumn(name = "tag_id")
    var tag: Tag,
    @Column(name = "Lubi")
    var like: Boolean
)
