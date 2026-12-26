package com.britcat.diary.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for reminders.
 */
@Entity(tableName = "reminders")
data class ReminderEntity(
    @PrimaryKey val id: String,
    val catId: String,
    val type: String,           // ReminderType.name
    val title: String,
    val scheduleJson: String?,
    val enabled: Boolean,
    val nextTriggerAt: Long?,
    val createdAt: Long
)
