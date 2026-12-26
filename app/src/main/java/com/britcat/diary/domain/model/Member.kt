package com.britcat.diary.domain.model

import java.util.UUID

/**
 * Domain model for a profile member.
 */
data class Member(
    val id: String = UUID.randomUUID().toString(),
    val profileId: String,
    val userId: String,
    val role: MemberRole = MemberRole.EDITOR,
    val userName: String = "",
    val userEmail: String = "",
    val invitedAt: Long = System.currentTimeMillis()
)

enum class MemberRole {
    OWNER, EDITOR, VIEWER
}
