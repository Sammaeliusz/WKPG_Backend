package com.wkgp.dataSources

import com.wkgp.model.GameTag
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

/**
 * Game tag repository
 *
 */
@Repository
interface GameTagRepository : JpaRepository<GameTag, Int>
