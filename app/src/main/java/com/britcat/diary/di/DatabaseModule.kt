package com.britcat.diary.di

import android.content.Context
import com.britcat.diary.data.local.AppDatabase
import com.britcat.diary.data.local.dao.CatProfileDao
import com.britcat.diary.data.local.dao.EventDao
import com.britcat.diary.data.local.dao.FoodBrandDao
import com.britcat.diary.data.local.dao.FoodTemplateDao
import com.britcat.diary.data.local.dao.MemberDao
import com.britcat.diary.data.local.dao.ReminderDao
import com.britcat.diary.data.local.dao.WeightDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module providing Room database and DAOs.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.create(context)
    }

    @Provides
    fun provideEventDao(database: AppDatabase): EventDao {
        return database.eventDao()
    }

    @Provides
    fun provideCatProfileDao(database: AppDatabase): CatProfileDao {
        return database.catProfileDao()
    }

    @Provides
    fun provideMemberDao(database: AppDatabase): MemberDao {
        return database.memberDao()
    }

    @Provides
    fun provideWeightDao(database: AppDatabase): WeightDao {
        return database.weightDao()
    }

    @Provides
    fun provideReminderDao(database: AppDatabase): ReminderDao {
        return database.reminderDao()
    }

    @Provides
    fun provideFoodBrandDao(database: AppDatabase): FoodBrandDao {
        return database.foodBrandDao()
    }

    @Provides
    fun provideFoodTemplateDao(database: AppDatabase): FoodTemplateDao {
        return database.foodTemplateDao()
    }
}
