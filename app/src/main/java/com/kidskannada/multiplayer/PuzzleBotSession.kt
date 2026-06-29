package com.kidskannada.multiplayer

import com.kidskannada.domain.model.KidsKannadaGame
import com.kidskannada.domain.model.Difficulty
import com.kidskannada.domain.model.LearningStepMode
import com.kidskannada.domain.model.MultiplayerMode
import com.kidskannada.domain.model.MultiplayerSession
import com.kidskannada.engine.KidsKannadaEngine
import com.kidskannada.engine.KidsKannadaGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: KidsKannadaGame? = null
    private var botGame: KidsKannadaGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = KidsKannadaGenerator.generate(seed, 1, difficulty)
        val game = KidsKannadaEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): KidsKannadaGame? = playerGame

    fun applyPlayerAction(game: KidsKannadaGame, action: (KidsKannadaGame) -> KidsKannadaGame): KidsKannadaGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): KidsKannadaGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            LearningStepMode.LEARN -> KidsKannadaEngine.nextStep(game)
            LearningStepMode.TRACE -> {
                var traced = game
                repeat(8) {
                    traced = KidsKannadaEngine.addTracePoint(traced, 0.5f, 0.5f)
                }
                KidsKannadaEngine.completeTrace(traced)
            }
            LearningStepMode.QUIZ -> {
                val answer = KidsKannadaEngine.botQuizAnswer(game) ?: return game
                KidsKannadaEngine.selectQuizAnswer(game, answer)
            }
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = KidsKannadaGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = KidsKannadaEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
