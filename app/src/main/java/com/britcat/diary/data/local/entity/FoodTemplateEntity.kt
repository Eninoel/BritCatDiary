package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for food templates (quick-add feeding presets).
 */
@Entity(tableName = "food_templates")
data class FoodTemplateEntity(
    @PrimaryKey val id: String,
    val catId: String,
    val name: String,
    val foodType: String,       // FoodType.name
    val brand: String?,
    val amount: Double?,
    val unit: String,           // AmountUnit.name
    val createdAt: Long
)
