package com.wkgp.dataSources

import com.wkgp.model.Tag
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TagRepository : JpaRepository<Tag, Int> {
    fun findByContentIgnoreCase(content: String): Tag?
}