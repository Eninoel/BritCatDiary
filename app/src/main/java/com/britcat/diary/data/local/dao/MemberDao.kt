package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.britcat.diary.data.local.entity.MemberEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for member operations.
 */
@Dao
interface MemberDao {

    @Query("SELECT * FROM members WHERE profileId = :profileId")
    fun getMembersForProfile(profileId: String): Flow<List<MemberEntity>>

    @Query("SELECT * FROM members WHERE profileId = :profileId AND userId = :userId")
    suspend fun getMember(profileId: String, userId: String): MemberEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(member: MemberEntity)

    @Delete
    suspend fun delete(member: MemberEntity)

    @Query("DELETE FROM members WHERE id = :memberId")
    suspend fun deleteById(memberId: String)

    @Query("DELETE FROM members WHERE profileId = :profileId AND userId = :userId")
    suspend fun deleteByUserAndProfile(profileId: String, userId: String)
}
