package kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.repository

import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.entity.Comic
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.*

interface SpringDataComicRepository : JpaRepository<Comic, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): Comic?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<Comic>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

@Repository
class JpaComicRepository(
    private val jpaRepository: SpringDataComicRepository
) : ComicRepository {

    override fun save(comic: Comic): Comic =
        jpaRepository.save(comic)

    override fun findByIdAndUserId(id: UUID, userId: UUID): Comic? =
        jpaRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<Comic> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}