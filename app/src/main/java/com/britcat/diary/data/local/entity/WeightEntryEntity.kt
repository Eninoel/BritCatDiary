package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for weight entries.
 */
@Entity(tableName = "weight_entries")
data class WeightEntryEntity(
    @PrimaryKey val id: String,
    val catId: String,
    val weightGrams: Int,
    val date: Long,
    val authorId: String,
    val syncStatus: String,
    val createdAt: Long
)
