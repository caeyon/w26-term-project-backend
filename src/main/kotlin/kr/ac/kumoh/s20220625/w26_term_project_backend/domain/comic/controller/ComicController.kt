package kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto.ComicResponse
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto.CreateComicRequest
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto.UpdateComicRequest
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.service.ComicService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.*
import java.util.*

@Tag(name = "Comics", description = "만화/웹툰 관리 API")
@RestController
@RequestMapping("/api/v1/comics")
class ComicController(
    private val comicService: ComicService
) {
    @Operation(summary = "만화/웹툰 등록")
    @PostMapping
    fun createComic(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreateComicRequest
    ): ResponseEntity<ComicResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED).body(comicService.createComic(userId, request))
    }

    @Operation(summary = "만화/웹툰 조회")
    @GetMapping("/{id}")
    fun getComic(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<ComicResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(comicService.getComic(userId, id))
    }

    @Operation(summary = "전체 조회")
    @GetMapping
    fun getAllComics(
        @AuthenticationPrincipal jwt: Jwt
    ): ResponseEntity<List<ComicResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(comicService.getAllComics(userId))
    }

    @Operation(summary = "만화/웹툰 수정")
    @PutMapping("/{id}")
    fun updateComic(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdateComicRequest
    ): ResponseEntity<ComicResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(comicService.updateComic(userId, id, request))
    }

    @Operation(summary = "만화/웹툰 삭제")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteComic(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ) {
        val userId = UUID.fromString(jwt.subject)
        comicService.deleteComic(userId, id)
    }
}