package com.britcat.diary.domain.model

import java.util.UUID

/**
 * Domain model for a reminder.
 */
data class Reminder(
    val id: String = UUID.randomUUID().toString(),
    val catId: String,
    val type: ReminderType,
    val title: String,
    val scheduleJson: String? = null,
    val enabled: Boolean = true,
    val nextTriggerAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)

enum class ReminderType {
    FEEDING, LITTER_CLEAN, PILL, DEWORM, VACCINE, VET_VISIT
}
