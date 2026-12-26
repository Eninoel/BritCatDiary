package com.britcat.diary.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.britcat.diary.data.local.entity.FoodBrandEntity
import kotlinx.coroutines.flow.Flow

/**
 * DAO for food brand operations.
 */
@Dao
interface FoodBrandDao {

    @Query("SELECT * FROM food_brands WHERE catId = :catId ORDER BY name ASC")
    fun getBrandsForCat(catId: String): Flow<List<FoodBrandEntity>>

    @Query("SELECT * FROM food_brands WHERE catId = :catId AND type = :type ORDER BY name ASC")
    fun getBrandsForCatByType(catId: String, type: String): Flow<List<FoodBrandEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(brand: FoodBrandEntity)

    @Delete
    suspend fun delete(brand: FoodBrandEntity)

    @Query("DELETE FROM food_brands WHERE id = :brandId")
    suspend fun deleteById(brandId: String)
}
