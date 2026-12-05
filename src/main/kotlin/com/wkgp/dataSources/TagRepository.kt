package com.wkgp.dataSources

import com.wkgp.model.Tag
import org.springframework.data.repository.CrudRepository
import org.springframework.stereotype.Repository

/**
 * Tag repository
 *
 */
@Repository
<<<<<<< Updated upstream
interface TagRepository : CrudRepository<Tag, Long> {

}
=======
interface TagRepository : JpaRepository<Tag, Int> {
    /**
     * Returns the tag by content ignore case
     *
     * @param content
     * @return the tag
     */
    fun findByContentIgnoreCase(content: String): Tag?
}
>>>>>>> Stashed changes
