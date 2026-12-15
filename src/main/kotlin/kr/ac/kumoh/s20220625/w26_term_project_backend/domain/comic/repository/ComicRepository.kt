package kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.repository

import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.entity.Comic
import java.util.*

interface ComicRepository {
    fun save(comic: Comic): Comic
    fun findByIdAndUserId(id: UUID, userId: UUID): Comic?
    fun findAllByUserId(userId: UUID): List<Comic>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}