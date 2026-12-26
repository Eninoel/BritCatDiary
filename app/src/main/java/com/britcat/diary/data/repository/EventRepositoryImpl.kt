package com.britcat.diary.data.repository

import com.britcat.diary.data.local.dao.EventDao
import com.britcat.diary.data.mapper.toDomain
import com.britcat.diary.data.mapper.toEntity
import com.britcat.diary.domain.model.Event
import com.britcat.diary.domain.repository.EventRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementation of EventRepository.
 * Offline-first: writes to Room, sync to Firestore handled by SyncWorker.
 */
@Singleton
class EventRepositoryImpl @Inject constructor(
    private val eventDao: EventDao
    // private val firestoreDataSource: FirestoreDataSource // Will be added in Stage Г
) : EventRepository {

    override fun getAllEventsForCat(catId: String): Flow<List<Event>> {
        return eventDao.getAllEventsForCat(catId).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getEventsForDay(catId: String, startOfDay: Long, endOfDay: Long): Flow<List<Event>> {
        return eventDao.getEventsForDay(catId, startOfDay, endOfDay).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getEventsForPeriod(catId: String, startTime: Long, endTime: Long): Flow<List<Event>> {
        return eventDao.getEventsForPeriod(catId, startTime, endTime).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getLastEvent(catId: String, type: String): Event? {
        return eventDao.getLastEvent(catId, type)?.toDomain()
    }

    override suspend fun getEventById(eventId: String): Event? {
        return eventDao.getEventById(eventId)?.toDomain()
    }

    override fun observeEventById(eventId: String): Flow<Event?> {
        return eventDao.observeEventById(eventId).map { it?.toDomain() }
    }

    override suspend fun addEvent(event: Event): Result<Unit> {
        return try {
            eventDao.insert(event.toEntity())
            // TODO: Enqueue sync worker (Stage Г)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun updateEvent(event: Event): Result<Unit> {
        return try {
            val updated = event.copy(updatedAt = System.currentTimeMillis())
            eventDao.update(updated.toEntity())
            // TODO: Enqueue sync worker (Stage Г)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteEvent(eventId: String): Result<Unit> {
        return try {
            eventDao.deleteById(eventId)
            // TODO: Enqueue sync worker (Stage Г)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun syncPendingEvents(): Result<Unit> {
        return try {
            val pending = eventDao.getPendingEvents()
            // TODO: Upload to Firestore (Stage Г)
            // For now, just mark as synced
            pending.forEach { entity ->
                eventDao.update(entity.copy(syncStatus = "SYNCED"))
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
