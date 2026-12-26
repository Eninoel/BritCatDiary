package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for cat profiles.
 */
@Entity(tableName = "cat_profiles")
data class CatProfileEntity(
    @PrimaryKey val id: String,
    val name: String,
    val birthDate: Long?,
    val photoUrl: String?,
    val sex: String,            // CatSex.name
    val color: String,
    val chipId: String?,
    val ownerId: String,
    val createdAt: Long,
    val updatedAt: Long
)
