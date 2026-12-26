package com.britcat.diary.di

import com.britcat.diary.data.repository.CatProfileRepositoryImpl
import com.britcat.diary.data.repository.EventRepositoryImpl
import com.britcat.diary.domain.repository.CatProfileRepository
import com.britcat.diary.domain.repository.EventRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module binding repository interfaces to implementations.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindEventRepository(impl: EventRepositoryImpl): EventRepository

    @Binds
    @Singleton
    abstract fun bindCatProfileRepository(impl: CatProfileRepositoryImpl): CatProfileRepository
}
