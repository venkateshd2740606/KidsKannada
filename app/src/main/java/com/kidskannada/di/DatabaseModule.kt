package com.kidskannada.di

import android.content.Context
import androidx.room.Room
import com.kidskannada.data.local.database.KidsKannadaDatabase
import com.kidskannada.data.local.database.dao.AchievementDao
import com.kidskannada.data.local.database.dao.ChallengeDao
import com.kidskannada.data.local.database.dao.EconomyDao
import com.kidskannada.data.local.database.dao.GameDao
import com.kidskannada.data.local.database.dao.ProfileDao
import com.kidskannada.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsKannadaDatabase =
        Room.databaseBuilder(context, KidsKannadaDatabase::class.java, "kidskannada.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsKannadaDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsKannadaDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsKannadaDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsKannadaDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsKannadaDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsKannadaDatabase): ProfileDao = db.profileDao()
}
