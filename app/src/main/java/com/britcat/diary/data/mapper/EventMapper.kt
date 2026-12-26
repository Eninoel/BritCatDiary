package com.britcat.diary.data.mapper

import com.britcat.diary.data.local.entity.EventEntity
import com.britcat.diary.domain.model.AppetiteLevel
import com.britcat.diary.domain.model.AmountUnit
import com.britcat.diary.domain.model.Event
import com.britcat.diary.domain.model.EventDetails
import com.britcat.diary.domain.model.EventType
import com.britcat.diary.domain.model.FoodType
import com.britcat.diary.domain.model.LitterProblem
import com.britcat.diary.domain.model.LitterSize
import com.britcat.diary.domain.model.LitterType
import com.britcat.diary.domain.model.SyncStatus
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/**
 * Mapper functions for converting between domain Event and Room EventEntity.
 */

private val json = Json { ignoreUnknownKeys = true; encodeDefaults = true }

fun EventEntity.toDomain(): Event {
    val eventType = EventType.valueOf(type)
    val syncStatus = try { SyncStatus.valueOf(syncStatus) } catch (_: Exception) { SyncStatus.PENDING }

    val details: EventDetails? = detailsJson?.let { jsonStr ->
        when (eventType) {
            EventType.FEEDING -> json.decodeFromString<EventDetails.Feeding>(jsonStr)
            EventType.LITTER -> json.decodeFromString<EventDetails.Litter>(jsonStr)
            else -> null
        }
    }

    return Event(
        id = id,
        catId = catId,
        type = eventType,
        timestamp = timestamp,
        authorId = authorId,
        details = details,
        note = note,
        photoUrl = photoUrl,
        syncStatus = syncStatus,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun Event.toEntity(): EventEntity {
    val detailsJson = details?.let { d ->
        when (d) {
            is EventDetails.Feeding -> json.encodeToString(d)
            is EventDetails.Litter -> json.encodeToString(d)
        }
    }

    return EventEntity(
        id = id,
        catId = catId,
        type = type.name,
        timestamp = timestamp,
        authorId = authorId,
        detailsJson = detailsJson,
        note = note,
        photoUrl = photoUrl,
        syncStatus = syncStatus.name,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
