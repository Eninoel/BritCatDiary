package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for events (feedings, litter, notes, etc.).
 */
@Entity(tableName = "events")
data class EventEntity(
    @PrimaryKey val id: String,
    val catId: String,
    val type: String,           // EventType.name
    val timestamp: Long,
    val authorId: String,
    val detailsJson: String?,   // Serialized EventDetails
    val note: String?,
    val photoUrl: String?,
    val syncStatus: String,     // SyncStatus.name
    val createdAt: Long,
    val updatedAt: Long
)
