package com.britcat.diary.data.mapper

import com.britcat.diary.data.local.entity.CatProfileEntity
import com.britcat.diary.domain.model.CatProfile
import com.britcat.diary.domain.model.CatSex

/**
 * Mapper functions for converting between domain CatProfile and Room CatProfileEntity.
 */

fun CatProfileEntity.toDomain(): CatProfile {
    return CatProfile(
        id = id,
        name = name,
        birthDate = birthDate,
        photoUrl = photoUrl,
        sex = try { CatSex.valueOf(sex) } catch (_: Exception) { CatSex.MALE },
        color = color,
        chipId = chipId,
        ownerId = ownerId,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}

fun CatProfile.toEntity(): CatProfileEntity {
    return CatProfileEntity(
        id = id,
        name = name,
        birthDate = birthDate,
        photoUrl = photoUrl,
        sex = sex.name,
        color = color,
        chipId = chipId,
        ownerId = ownerId,
        createdAt = createdAt,
        updatedAt = updatedAt
    )
}
