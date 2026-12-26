package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for food brands.
 */
@Entity(tableName = "food_brands")
data class FoodBrandEntity(
    @PrimaryKey val id: String,
    val catId: String,
    val name: String,
    val type: String,           // FoodType.name
    val isCustom: Boolean,
    val createdAt: Long
)
