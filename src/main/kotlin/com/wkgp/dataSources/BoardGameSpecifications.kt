package com.wkgp.dataSources

import com.wkgp.model.BoardGame
import com.wkgp.model.GameTag
import com.wkgp.model.Instance
import jakarta.persistence.criteria.JoinType
import org.springframework.data.jpa.domain.Specification
import java.time.LocalTime

object BoardGameSpecifications {

    fun filterGames(
        ownerIds: List<Int>?,
        coop: Boolean?,
        genre: String?,
        minPlayers: Int?,
        maxPlayers: Int?,
        maxWeight: Double?,
        maxTime: LocalTime?,
        likedTags: Set<String>,
        unlikedTags: Set<String>
    ): Specification<BoardGame> {
        return Specification { root, query, cb ->
            query.distinct(true)
            val predicates = mutableListOf<jakarta.persistence.criteria.Predicate>()

            if (!ownerIds.isNullOrEmpty()) {
                val instanceJoin = root.join<BoardGame, Instance>("libraries", JoinType.LEFT)
                predicates.add(instanceJoin.get<Any>("player").get<Int>("id").`in`(ownerIds))
            }

            coop?.let { predicates.add(cb.equal(root.get<Boolean>("coop"), it)) }

            genre?.ifBlank { null }?.let {
                predicates.add(cb.equal(cb.lower(root.get("genre")), it.lowercase()))
            }

            minPlayers?.let { predicates.add(cb.greaterThanOrEqualTo(root.get("maxPlayers"), it)) }
            maxPlayers?.let { predicates.add(cb.lessThanOrEqualTo(root.get("minPlayers"), it)) }
            maxWeight?.let { predicates.add(cb.lessThanOrEqualTo(root.get("weight"), it)) }
            maxTime?.let { predicates.add(cb.lessThanOrEqualTo(root.get("time"), it)) }

            if (likedTags.isNotEmpty()) {
                val tagJoin = root.join<BoardGame, GameTag>("gameTags", JoinType.LEFT)
                predicates.add(tagJoin.get<Any>("tag").get<String>("content").`in`(likedTags))
            }

            if (unlikedTags.isNotEmpty()) {
                val tagJoin = root.join<BoardGame, GameTag>("gameTags", JoinType.LEFT)
                predicates.add(cb.not(tagJoin.get<Any>("tag").get<String>("content").`in`(unlikedTags)))
            }

            cb.and(*predicates.toTypedArray())
        }
    }
}