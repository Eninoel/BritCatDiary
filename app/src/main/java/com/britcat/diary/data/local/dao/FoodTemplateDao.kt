package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.britcat.diary.data.local.entity.FoodTemplateEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for food template operations.
 */
@Dao
interface FoodTemplateDao {

    @Query("SELECT * FROM food_templates WHERE catId = :catId ORDER BY createdAt DESC")
    fun getTemplatesForCat(catId: String): Flow<List<FoodTemplateEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(template: FoodTemplateEntity)

    @Delete
    suspend fun delete(template: FoodTemplateEntity)

    @Query("DELETE FROM food_templates WHERE id = :templateId")
    suspend fun deleteById(templateId: String)
}
