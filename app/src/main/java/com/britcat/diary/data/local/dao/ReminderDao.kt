package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.britcat.diary.data.local.entity.ReminderEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for reminder operations.
 */
@Dao
interface ReminderDao {

    @Query("SELECT * FROM reminders WHERE catId = :catId ORDER BY nextTriggerAt ASC")
    fun getRemindersForCat(catId: String): Flow<List<ReminderEntity>>

    @Query("SELECT * FROM reminders WHERE enabled = 1 AND nextTriggerAt <= :now ORDER BY nextTriggerAt ASC")
    suspend fun getDueReminders(now: Long): List<ReminderEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(reminder: ReminderEntity)

    @Update
    suspend fun update(reminder: ReminderEntity)

    @Delete
    suspend fun delete(reminder: ReminderEntity)

    @Query("DELETE FROM reminders WHERE id = :reminderId")
    suspend fun deleteById(reminderId: String)
}
