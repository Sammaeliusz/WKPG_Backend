package com.wkgp.dataSources

import com.wkgp.model.BoardGame
import com.wkgp.model.PlayerTag
import com.wkgp.model.Tag
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.CrudRepository
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.sql.Time
import java.util.List

@Repository
interface BoardGameRepository : CrudRepository<BoardGame, Long> {
    fun findById(id: Int): BoardGame?
    fun findByName(@Param("name") name: String): BoardGame?
    fun findAllByWeightBetween(minWeight: Double, maxWeight: Double): MutableList<BoardGame>
    fun findAllByTimeBetween(minTime: Time, maxTime: Time): MutableList<BoardGame>
    fun findAllByGameTags(gameTags: MutableSet<Tag>): MutableList<BoardGame>
    fun findAllByCoop(coop: Boolean): kotlin.collections.MutableList<com.wkgp.model.BoardGame>

    @Query("""
    SELECT DISTINCT g FROM BoardGame g
    JOIN g.gameTags t
    WHERE (:hasLiked = false OR t IN :likedTags)
      AND (:hasUnliked = false OR NOT EXISTS (
          SELECT 1 FROM BoardGame g2
          JOIN g2.gameTags t2
          WHERE g2 = g AND t2 IN :unlikedTags
      ))
""")
    fun findLikedGames(
        @Param("likedTags") likedTags: Set<Tag>,
        @Param("hasLiked") hasLiked: Boolean,
        @Param("unlikedTags") unlikedTags: Set<Tag>,
        @Param("hasUnliked") hasUnliked: Boolean
    ): MutableList<BoardGame>
}
