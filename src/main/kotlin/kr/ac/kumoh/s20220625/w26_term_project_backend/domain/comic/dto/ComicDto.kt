package kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.entity.Comic
import java.time.OffsetDateTime
import java.util.*

@Schema(description = "만화/웹툰 생성 요청")
data class CreateComicRequest(
    @field:NotBlank(message = "제목은 필수입니다.")
    @field:Schema(description = "작품 제목", example = "강철의 연금술사")
    val title: String,

    @field:NotBlank(message = "작가는 필수입니다.")
    @field:Schema(description = "작가명", example = "아라카와 히로무")
    val author: String,

    @field:Min(1) @field:Max(5)
    @field:Schema(description = "평점 (1~5)", example = "4")
    val rating: Int,

    @field:NotBlank(message = "감상평은 필수입니다.")
    @field:Schema(description = "감상평 내용", example = "아직 덜 읽었는데 세계관이 탄탄하고 전개 흥미진진해서 계속 읽게 된다.")
    val review: String,

    @field:Schema(description = "표지 이미지 URL", example = "https://image.yes24.com/goods/1383126/XL")
    val imageUrl: String? = null
) {
    fun toEntity(userId: UUID) = Comic(
        userId = userId,
        title = title,
        author = author,
        rating = rating,
        review = review,
        imageUrl = imageUrl
    )
}

@Schema(description = "만화/웹툰 수정 요청")
data class UpdateComicRequest(
    @field:NotBlank(message = "제목은 필수입니다.")
    @field:Schema(description = "작품 제목", example = "강철의 연금술사")
    val title: String,

    @field:NotBlank(message = "작가는 필수입니다.")
    @field:Schema(description = "작가명", example = "아라카와 히로무")
    val author: String,

    @field:Min(1) @field:Max(5)
    @field:Schema(description = "평점 (1~5)", example = "5")
    val rating: Int,

    @field:NotBlank(message = "감상평은 필수입니다.")
    @field:Schema(description = "감상평 내용", example = "등가교환이라는 주제를 처음부터 끝까지 흔들림 없이 풀어낸 완성도 높은 서사. 떡밥 회수와 결말까지 군더더기 없는 명작이다.")
    val review: String,

    @field:Schema(description = "표지 이미지 URL", example = "https://image.yes24.com/goods/1383126/XL")
    val imageUrl: String? = null
)

@Schema(description = "만화/웹툰 응답")
data class ComicResponse(
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val title: String,
    val author: String,
    val rating: Int,
    val review: String,
    val imageUrl: String?
) {
    companion object {
        fun from(comic: Comic) = ComicResponse(
            id = comic.id,
            createdAt = comic.createdAt,
            userId = comic.userId,
            title = comic.title,
            author = comic.author,
            rating = comic.rating,
            review = comic.review,
            imageUrl = comic.imageUrl
        )
    }
}