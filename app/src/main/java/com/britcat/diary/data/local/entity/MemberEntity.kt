package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for profile members.
 */
@Entity(tableName = "members")
data class MemberEntity(
    @PrimaryKey val id: String,
    val profileId: String,
    val userId: String,
    val role: String,           // MemberRole.name
    val userName: String,
    val userEmail: String,
    val invitedAt: Long
)
