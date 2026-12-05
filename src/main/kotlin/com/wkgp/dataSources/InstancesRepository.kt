package com.wkgp.dataSources

import com.wkgp.model.Instance
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface InstancesRepository : JpaRepository<Instance, Int> {
    fun findAllByPlayerId(playerId: Int): List<Instance>
    fun findByIdAndPlayerId(id: Int, playerId: Int): Instance?
    fun findAllByPlayerIdAndAvailable(playerId: Int, available: Boolean): List<Instance>
    fun findAllByPlayerIdAndGameId(playerId: Int, gameId: Int): List<Instance>
}
