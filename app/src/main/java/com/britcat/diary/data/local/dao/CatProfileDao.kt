package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.britcat.diary.data.local.entity.CatProfileEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for cat profile operations.
 */
@Dao
interface CatProfileDao {

    @Query("SELECT * FROM cat_profiles WHERE ownerId = :ownerId ORDER BY createdAt DESC")
    fun getProfilesForOwner(ownerId: String): Flow<List<CatProfileEntity>>

    @Query("SELECT * FROM cat_profiles WHERE id = :profileId")
    suspend fun getProfileById(profileId: String): CatProfileEntity?

    @Query("SELECT * FROM cat_profiles WHERE id = :profileId")
    fun observeProfileById(profileId: String): Flow<CatProfileEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: CatProfileEntity)

    @Update
    suspend fun update(profile: CatProfileEntity)

    @Delete
    suspend fun delete(profile: CatProfileEntity)

    @Query("DELETE FROM cat_profiles WHERE id = :profileId")
    suspend fun deleteById(profileId: String)
}
