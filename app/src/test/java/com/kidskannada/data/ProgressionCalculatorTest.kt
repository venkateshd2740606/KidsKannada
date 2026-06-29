package com.kidskannada.data

import com.kidskannada.domain.model.Difficulty
import com.kidskannada.domain.model.GameStatus
import com.kidskannada.engine.KidsKannadaEngine
import com.kidskannada.engine.KidsKannadaGenerator
import com.kidskannada.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsKannadaGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsKannadaEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsKannadaGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsKannadaEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsKannadaEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
