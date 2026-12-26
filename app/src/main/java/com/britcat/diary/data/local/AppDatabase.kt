package com.britcat.diary.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.britcat.diary.data.local.dao.CatProfileDao
import com.britcat.diary.data.local.dao.EventDao
import com.britcat.diary.data.local.dao.FoodBrandDao
import com.britcat.diary.data.local.dao.FoodTemplateDao
import com.britcat.diary.data.local.dao.MemberDao
import com.britcat.diary.data.local.dao.ReminderDao
import com.britcat.diary.data.local.dao.WeightDao
import com.britcat.diary.data.local.entity.CatProfileEntity
import com.britcat.diary.data.local.entity.EventEntity
import com.britcat.diary.data.local.entity.FoodBrandEntity
import com.britcat.diary.data.local.entity.FoodTemplateEntity
import com.britcat.diary.data.local.entity.MemberEntity
import com.britcat.diary.data.local.entity.ReminderEntity
import com.britcat.diary.data.local.entity.WeightEntryEntity

/**
 * Room database for BritCat Diary.
 * Version 1 — initial schema.
 */
@Database(
    entities = [
        EventEntity::class,
        CatProfileEntity::class,
        MemberEntity::class,
        WeightEntryEntity::class,
        ReminderEntity::class,
        FoodBrandEntity::class,
        FoodTemplateEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun eventDao(): EventDao
    abstract fun catProfileDao(): CatProfileDao
    abstract fun memberDao(): MemberDao
    abstract fun weightDao(): WeightDao
    abstract fun reminderDao(): ReminderDao
    abstract fun foodBrandDao(): FoodBrandDao
    abstract fun foodTemplateDao(): FoodTemplateDao

    companion object {
        private const val DATABASE_NAME = "britcat_diary.db"

        fun create(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                DATABASE_NAME
            )
                .fallbackToDestructiveMigration() // TODO: implement proper migrations
                .build()
        }
    }
}
