package com.kidskannada.di

import com.kidskannada.data.repository.ChallengeRepositoryImpl
import com.kidskannada.data.repository.GameRepositoryImpl
import com.kidskannada.data.repository.PreferencesRepositoryImpl
import com.kidskannada.data.repository.ProgressionRepositoryImpl
import com.kidskannada.domain.repository.ChallengeRepository
import com.kidskannada.domain.repository.GameRepository
import com.kidskannada.domain.repository.PreferencesRepository
import com.kidskannada.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
