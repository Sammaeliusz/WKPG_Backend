package com.wkgp.dataSources

import com.wkgp.model.BoardGame
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.stereotype.Repository

@Repository
interface BoardGameRepository : JpaRepository<BoardGame, Int>, JpaSpecificationExecutor<BoardGame> {
    fun findByNameIgnoreCase(name: String): BoardGame?
}