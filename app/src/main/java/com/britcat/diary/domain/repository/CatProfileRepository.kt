package com.britcat.diary.domain.repository

import com.britcat.diary.domain.model.CatProfile
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for cat profile operations.
 */
interface CatProfileRepository {

    fun getProfilesForOwner(ownerId: String): Flow<List<CatProfile>>

    suspend fun getProfileById(profileId: String): CatProfile?

    fun observeProfileById(profileId: String): Flow<CatProfile?>

    suspend fun createProfile(profile: CatProfile): Result<String>

    suspend fun updateProfile(profile: CatProfile): Result<Unit>

    suspend fun deleteProfile(profileId: String): Result<Unit>
}
