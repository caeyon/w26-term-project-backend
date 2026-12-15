package kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.service

import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto.ComicResponse
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto.CreateComicRequest
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto.UpdateComicRequest
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.repository.ComicRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.*

@Service
@Transactional(readOnly = true)
class ComicService(
    private val comicRepository: ComicRepository
) {
    @Transactional
    fun createComic(userId: UUID, request: CreateComicRequest): ComicResponse {
        val saved = comicRepository.save(request.toEntity(userId))
        return ComicResponse.from(saved)
    }

    fun getComic(userId: UUID, id: UUID): ComicResponse {
        val comic = comicRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 만화/웹툰을 찾을 수 없습니다: $id")
        return ComicResponse.from(comic)
    }

    fun getAllComics(userId: UUID): List<ComicResponse> =
        comicRepository.findAllByUserId(userId).map(ComicResponse::from)

    @Transactional
    fun updateComic(userId: UUID, id: UUID, request: UpdateComicRequest): ComicResponse {
        val existing = comicRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 만화/웹툰을 찾을 수 없습니다: $id")

        existing.title = request.title
        existing.author = request.author
        existing.rating = request.rating
        existing.review = request.review
        existing.imageUrl = request.imageUrl

        return ComicResponse.from(comicRepository.save(existing))
    }

    @Transactional
    fun deleteComic(userId: UUID, id: UUID) {
        if (!comicRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 만화/웹툰을 찾을 수 없습니다: $id")
        }
    }
}