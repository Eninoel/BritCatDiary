package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.britcat.diary.data.local.entity.EventEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for event operations.
 */
@Dao
interface EventDao {

    @Query("SELECT * FROM events WHERE catId = :catId ORDER BY timestamp DESC")
    fun getAllEventsForCat(catId: String): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE catId = :catId AND timestamp BETWEEN :startOfDay AND :endOfDay ORDER BY timestamp DESC")
    fun getEventsForDay(catId: String, startOfDay: Long, endOfDay: Long): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE catId = :catId AND timestamp BETWEEN :startTime AND :endTime ORDER BY timestamp DESC")
    fun getEventsForPeriod(catId: String, startTime: Long, endTime: Long): Flow<List<EventEntity>>

    @Query("SELECT * FROM events WHERE catId = :catId AND type = :type ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLastEvent(catId: String, type: String): EventEntity?

    @Query("SELECT * FROM events WHERE id = :eventId")
    suspend fun getEventById(eventId: String): EventEntity?

    @Query("SELECT * FROM events WHERE id = :eventId")
    fun observeEventById(eventId: String): Flow<EventEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: EventEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(events: List<EventEntity>)

    @Update
    suspend fun update(event: EventEntity)

    @Delete
    suspend fun delete(event: EventEntity)

    @Query("DELETE FROM events WHERE id = :eventId")
    suspend fun deleteById(eventId: String)

    @Query("SELECT * FROM events WHERE syncStatus = 'PENDING'")
    suspend fun getPendingEvents(): List<EventEntity>

    @Query("SELECT COUNT(*) FROM events WHERE catId = :catId")
    fun getEventCount(catId: String): Flow<Int>
}
