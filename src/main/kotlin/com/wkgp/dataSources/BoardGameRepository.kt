package com.wkgp.dataSources

import com.wkgp.model.BoardGame
import com.wkgp.model.Tag
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import java.time.LocalTime

/**
 * Board game repository
 *
 */
@Repository
interface BoardGameRepository : JpaRepository<BoardGame, Int> {
    /**
     * Returns the by name ignore case
     *
     * @param name
     * @return the board game
     */
    fun findByNameIgnoreCase(name: String): BoardGame?

    /**
     * Filters the games
     *
     * @param applyLibraries the apply libraries
     * @param ownerIds the owner ids
     * @param coop
     * @param genre
     * @param minPlayers the min players
     * @param maxPlayers the max players
     * @param maxWeight the max weight
     * @param maxTime the max time
     * @param hasLiked the has liked
     * @param likedTags the liked tags
     * @param hasUnliked the has unliked
     * @param unlikedTags the unliked tags
     * @return the board games
     */
interface BoardGameRepository : JpaRepository<BoardGame, Int> {
    fun findByNameIgnoreCase(name: String): BoardGame?

    @Query(
        """
        SELECT DISTINCT g FROM BoardGame g
        LEFT JOIN Instance i ON i.game = g
        WHERE (:applyLibraries = false OR i.player.id IN :ownerIds)
          AND (:coop IS NULL OR g.coop = :coop)
          AND (:genre IS NULL OR LOWER(g.genre) = LOWER(:genre))
          AND (:minPlayers IS NULL OR g.maxPlayers >= :minPlayers)
          AND (:maxPlayers IS NULL OR g.minPlayers <= :maxPlayers)
          AND (:maxWeight IS NULL OR g.weight <= :maxWeight)
          AND (:maxTime IS NULL OR g.time <= :maxTime)
          AND (:hasLiked = false OR EXISTS (
              SELECT 1 FROM GameTag gt
              WHERE gt.game = g AND gt.tag IN :likedTags
          ))
          AND (:hasUnliked = false OR NOT EXISTS (
              SELECT 1 FROM GameTag gt2
              WHERE gt2.game = g AND gt2.tag IN :unlikedTags
          ))
        """
    )
    fun searchGames(
        @Param("applyLibraries") applyLibraries: Boolean,
        @Param("ownerIds") ownerIds: Set<Int>,
        @Param("coop") coop: Boolean?,
        @Param("genre") genre: String?,
        @Param("minPlayers") minPlayers: Int?,
        @Param("maxPlayers") maxPlayers: Int?,
        @Param("maxWeight") maxWeight: Double?,
        @Param("maxTime") maxTime: LocalTime?, 
        @Param("hasLiked") hasLiked: Boolean,
        @Param("likedTags") likedTags: Set<Tag>,
        @Param("hasUnliked") hasUnliked: Boolean,
        @Param("unlikedTags") unlikedTags: Set<Tag>
    ): List<BoardGame>
}