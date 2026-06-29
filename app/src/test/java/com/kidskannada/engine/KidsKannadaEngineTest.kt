package com.kidskannada.engine

import com.kidskannada.domain.model.Difficulty
import org.junit.Assert.*
import org.junit.Test

class KidsKannadaEngineTest {

    @Test fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsKannadaEngine.validateLevel(level))
    }

    @Test fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsKannadaEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = KidsKannadaEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsKannadaEngine.createInitialGame(level)
        game = KidsKannadaEngine.nextStep(game)
        game = KidsKannadaEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(KidsKannadaEngine.canNextStep(game))
    }

    @Test fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsKannadaEngine.createInitialGame(level)
        game = KidsKannadaEngine.nextStep(game)
        game = KidsKannadaEngine.completeTrace(game)
        game = KidsKannadaEngine.nextStep(game)
        game = KidsKannadaEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsKannadaEngine.createInitialGame(level)
        game = KidsKannadaEngine.nextStep(game)
        repeat(KidsKannadaEngine.TRACE_MIN_POINTS) { game = KidsKannadaEngine.addTracePoint(game, 0.5f, 0.5f) }
        assertTrue(game.traceCompleted)
    }

    @Test fun generatedLevel_isValid() {
        val level = KidsKannadaGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsKannadaEngine.validateLevel(level))
    }

    @Test fun generator_sameSeed_producesSameQuizOptions() {
        val a = KidsKannadaGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = KidsKannadaGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsKannadaEngine.createInitialGame(level)
        game = KidsKannadaEngine.nextStep(game)
        game = KidsKannadaEngine.completeTrace(game)
        game = KidsKannadaEngine.nextStep(game)
        assertTrue(KidsKannadaEngine.canApplyHint(game))
        val hinted = KidsKannadaEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}
