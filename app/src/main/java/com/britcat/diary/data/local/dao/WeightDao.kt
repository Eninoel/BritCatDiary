package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.britcat.diary.data.local.entity.WeightEntryEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for weight entry operations.
 */
@Dao
interface WeightDao {

    @Query("SELECT * FROM weight_entries WHERE catId = :catId ORDER BY date DESC")
    fun getWeightEntriesForCat(catId: String): Flow<List<WeightEntryEntity>>

    @Query("SELECT * FROM weight_entries WHERE catId = :catId ORDER BY date DESC LIMIT 1")
    suspend fun getLatestWeight(catId: String): WeightEntryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: WeightEntryEntity)

    @Update
    suspend fun update(entry: WeightEntryEntity)

    @Delete
    suspend fun delete(entry: WeightEntryEntity)

    @Query("DELETE FROM weight_entries WHERE id = :entryId")
    suspend fun deleteById(entryId: String)

    @Query("SELECT * FROM weight_entries WHERE syncStatus = 'PENDING'")
    suspend fun getPendingEntries(): List<WeightEntryEntity>
}
