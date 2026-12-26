package com.britcat.diary.domain.model

import kotlinx.serialization.Serializable
import java.util.UUID

/**
 * Domain model for a cat event (feeding, litter, weight, medication, note).
 */
data class Event(
    val id: String = UUID.randomUUID().toString(),
    val catId: String,
    val type: EventType,
    val timestamp: Long = System.currentTimeMillis(),
    val authorId: String,
    val details: EventDetails? = null,
    val note: String? = null,
    val photoUrl: String? = null,
    val syncStatus: SyncStatus = SyncStatus.PENDING,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

/**
 * Types of events that can be recorded.
 */
enum class EventType {
    FEEDING,
    LITTER,
    WEIGHT,
    MEDICATION,
    NOTE,
    LITTER_CLEAN
}

/**
 * Sealed class for event-specific details.
 * Serializable for JSON storage in Room detailsJson column.
 */
@Serializable
sealed class EventDetails {
    @Serializable
    data class Feeding(
        val foodType: FoodType,
        val brand: String? = null,
        val amount: Double? = null,
        val unit: AmountUnit = AmountUnit.GRAMS,
        val appetite: AppetiteLevel = AppetiteLevel.ALL
    ) : EventDetails()

    @Serializable
    data class Litter(
        val litterType: LitterType,
        val consistency: Int? = null,     // 1-5 scale
        val size: LitterSize = LitterSize.NORMAL,
        val hasProblems: Boolean = false,
        val problems: List<LitterProblem> = emptyList()
    ) : EventDetails()
}

@Serializable
enum class FoodType {
    DRY, WET, TREAT, WATER, SUPPLEMENT, OTHER
}

@Serializable
enum class AmountUnit {
    GRAMS, PORTIONS
}

@Serializable
enum class AppetiteLevel {
    ALL, PARTIAL, REFUSED
}

@Serializable
enum class LitterType {
    PEE, POOP, BOTH
}

@Serializable
enum class LitterSize {
    SMALL, NORMAL, LARGE
}

@Serializable
enum class LitterProblem {
    STRAIN, BLOOD, MISSED
}

enum class SyncStatus {
    PENDING, SYNCED, CONFLICT
}
