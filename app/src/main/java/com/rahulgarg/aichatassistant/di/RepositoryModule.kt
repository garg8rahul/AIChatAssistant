package com.rahulgarg.aichatassistant.di

import com.rahulgarg.aichatassistant.data.repoImplementation.AIRepositoryImpl
import com.rahulgarg.aichatassistant.domain.repo.AIRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindAIRepository(impl : AIRepositoryImpl) : AIRepository
}