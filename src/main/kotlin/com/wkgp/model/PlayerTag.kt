package com.wkgp.model

import jakarta.persistence.*
import java.io.Serializable

@Embeddable
data class PlayerTagId(
    @Column(name = "Gracz_Id")
    var playerId: Int = 0,

    @Column(name = "Tag_Id")
    var tagId: Int = 0
) : Serializable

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
@Table(name = "TAG_GRACZE")
class PlayerTag(
    @EmbeddedId
    var id: PlayerTagId = PlayerTagId(),

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("playerId")
    @JoinColumn(name = "Gracz_Id")
    var player: Player,

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("tagId")
    @JoinColumn(name = "Tag_Id")
    var tag: Tag,

    @Column(name = "Lubi", nullable = false)
    var like: Boolean
)