package com.britcat.diary.data.repository

import com.britcat.diary.data.local.dao.CatProfileDao
import com.britcat.diary.data.mapper.toDomain
import com.britcat.diary.data.mapper.toEntity
import com.britcat.diary.domain.model.CatProfile
import com.britcat.diary.domain.repository.CatProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of CatProfileRepository.
 * Offline-first: writes to Room, sync to Firestore handled by SyncWorker.
 */
@Singleton
class CatProfileRepositoryImpl @Inject constructor(
    private val catProfileDao: CatProfileDao
    // private val firestoreDataSource: FirestoreDataSource // Will be added in Stage Г
) : CatProfileRepository {

    override fun getProfilesForOwner(ownerId: String): Flow<List<CatProfile>> {
        return catProfileDao.getProfilesForOwner(ownerId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getProfileById(profileId: String): CatProfile? {
        return catProfileDao.getProfileById(profileId)?.toDomain()
    }

    override fun observeProfileById(profileId: String): Flow<CatProfile?> {
        return catProfileDao.observeProfileById(profileId).map { it?.toDomain() }
    }

    override suspend fun createProfile(profile: CatProfile): Result<String> {
        return try {
            catProfileDao.insert(profile.toEntity())
            Result.success(profile.id)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateProfile(profile: CatProfile): Result<Unit> {
        return try {
            val updated = profile.copy(updatedAt = System.currentTimeMillis())
            catProfileDao.update(updated.toEntity())
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteProfile(profileId: String): Result<Unit> {
        return try {
            catProfileDao.deleteById(profileId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
