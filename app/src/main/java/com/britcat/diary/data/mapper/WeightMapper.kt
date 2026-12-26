package com.britcat.diary.data.mapper

import com.britcat.diary.data.local.entity.WeightEntryEntity
import com.britcat.diary.domain.model.SyncStatus
import com.britcat.diary.domain.model.WeightEntry

/**
 * Mapper functions for converting between domain WeightEntry and Room WeightEntryEntity.
 */

fun WeightEntryEntity.toDomain(): WeightEntry {
    return WeightEntry(
        id = id,
        catId = catId,
        weightGrams = weightGrams,
        date = date,
        authorId = authorId,
        syncStatus = try { SyncStatus.valueOf(syncStatus) } catch (_: Exception) { SyncStatus.PENDING },
        createdAt = createdAt
    )
}

fun WeightEntry.toEntity(): WeightEntryEntity {
    return WeightEntryEntity(
        id = id,
        catId = catId,
        weightGrams = weightGrams,
        date = date,
        authorId = authorId,
        syncStatus = syncStatus.name,
        createdAt = createdAt
    )
}
