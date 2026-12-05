package com.wkgp.dataSources

import com.wkgp.model.PlayerTag
import com.wkgp.model.Tag
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

/**
 * Player tag repository
 *
 */
@Repository
interface PlayerTagRepository: CrudRepository<PlayerTag, Long> {

}