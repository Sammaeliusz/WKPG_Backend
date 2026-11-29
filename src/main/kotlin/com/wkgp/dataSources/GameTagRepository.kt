package com.wkgp.dataSources

import com.wkgp.model.GameTag
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface GameTagRepository : JpaRepository<GameTag, Int>
