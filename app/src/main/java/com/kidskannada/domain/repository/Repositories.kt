package com.kidskannada.domain.repository

import com.kidskannada.domain.model.Achievement
import com.kidskannada.domain.model.ChallengeRecord
import com.kidskannada.domain.model.ChallengeType
import com.kidskannada.domain.model.KidsKannadaGame
import com.kidskannada.domain.model.KidsKannadaLevel
import com.kidskannada.domain.model.Difficulty
import com.kidskannada.domain.model.EconomyState
import com.kidskannada.domain.model.PuzzleProfile
import com.kidskannada.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsKannadaGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsKannadaGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsKannadaGame?
    suspend fun createEndlessGame(wave: Int): KidsKannadaGame
    suspend fun saveGame(game: KidsKannadaGame): Long
    suspend fun getGame(gameId: Long): KidsKannadaGame?
    suspend fun getInProgressGame(): KidsKannadaGame?
    fun observeInProgressGame(): Flow<KidsKannadaGame?>
    suspend fun completeGame(game: KidsKannadaGame): KidsKannadaGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsKannadaLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsKannadaGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsKannadaGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsKannadaGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidskannada.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidskannada.domain.model.UserPreferences) -> com.kidskannada.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
