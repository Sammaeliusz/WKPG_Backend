package com.wkgp.dataSources

import com.wkgp.model.Player
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PlayerRepository : JpaRepository<Player, Int> {
    fun findByEmailIgnoreCase(email: String): Player?
    fun findByEmailIgnoreCaseAndPin(email: String, pin: Int): Player?
    fun findByNameIgnoreCase(name: String): Player?
}