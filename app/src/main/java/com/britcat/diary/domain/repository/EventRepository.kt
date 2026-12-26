package com.britcat.diary.domain.repository

import com.britcat.diary.domain.model.Event
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for event operations.
 */
interface EventRepository {

    fun getAllEventsForCat(catId: String): Flow<List<Event>>

    fun getEventsForDay(catId: String, startOfDay: Long, endOfDay: Long): Flow<List<Event>>

    fun getEventsForPeriod(catId: String, startTime: Long, endTime: Long): Flow<List<Event>>

    suspend fun getLastEvent(catId: String, type: String): Event?

    suspend fun getEventById(eventId: String): Event?

    fun observeEventById(eventId: String): Flow<Event?>

    suspend fun addEvent(event: Event): Result<Unit>

    suspend fun updateEvent(event: Event): Result<Unit>

    suspend fun deleteEvent(eventId: String): Result<Unit>

    suspend fun syncPendingEvents(): Result<Unit>
}
