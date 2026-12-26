package com.britcat.diary.domain.model

import java.util.UUID

/**
 * Domain model for a user.
 */
data class User(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String? = null
)
