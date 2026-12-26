package com.britcat.diary.domain.model

import java.util.UUID

/**
 * Domain model for a cat profile.
 */
data class CatProfile(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val birthDate: Long? = null,
    val photoUrl: String? = null,
    val sex: CatSex = CatSex.MALE,
    val color: String = "",
    val chipId: String? = null,
    val ownerId: String,
    val members: List<Member> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

enum class CatSex {
    MALE, FEMALE
}
