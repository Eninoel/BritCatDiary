package com.britcat.diary.domain.model

import java.util.UUID

/**
 * Domain model for a weight entry.
 */
data class WeightEntry(
    val id: String = UUID.randomUUID().toString(),
    val catId: String,
    val weightGrams: Int,
    val date: Long = System.currentTimeMillis(),
    val authorId: String,
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis()
)
