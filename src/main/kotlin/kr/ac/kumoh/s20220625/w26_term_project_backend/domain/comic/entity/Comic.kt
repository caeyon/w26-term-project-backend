package kr.ac.kumoh.s20220625.w26_term_project_backend.domain.comic.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "comics")
class Comic(
    @Id
    val id: UUID = UUID.randomUUID(),
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
    val userId: UUID,
    var title: String,
    var author: String,
    var rating: Int,

    @Column(columnDefinition = "TEXT")
    var review: String,
    @Column(columnDefinition = "TEXT")
    var imageUrl: String? = null
)