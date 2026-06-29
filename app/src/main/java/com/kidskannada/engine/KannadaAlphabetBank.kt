package com.kidskannada.engine

import com.kidskannada.domain.model.KannadaAlphabetEntry

object KannadaAlphabetBank {

    val all: List<KannadaAlphabetEntry> = listOf(
        entry("ಅ", "a", "ಅಮ್ಮ", "Mother", "👩", listOf("ಆ", "ಇ", "ಉ")),
        entry("ಆ", "aa", "ಆಡು", "Goat", "🐐", listOf("ಅ", "ಈ", "ಊ")),
        entry("ಇ", "i", "ಇಲಿ", "Rat", "🐭", listOf("ಈ", "ಎ", "ಅ")),
        entry("ಈ", "ii", "ಈರುಬೋಟ", "Fly", "🪰", listOf("ಇ", "ಐ", "ಒ")),
        entry("ಉ", "u", "ಉರುಳೆ", "Potato", "🥔", listOf("ಊ", "ಅ", "ಎ")),
        entry("ಊ", "uu", "ಊಯಾಲ", "Swing", "🛝", listOf("ಉ", "ಓ", "ಆ")),
        entry("ಎ", "e", "ಎಲಿ", "Mouse", "🐁", listOf("ಏ", "ಇ", "ಒ")),
        entry("ಏ", "ee", "ಏಣಿ", "Ladder", "🪜", listOf("ಎ", "ಐ", "ಅ")),
        entry("ಐ", "ai", "ಐದು", "Five", "5️⃣", listOf("ಒ", "ಓ", "ಈ")),
        entry("ಒ", "o", "ಒಂಟೆ", "Camel", "🐫", listOf("ಓ", "ಉ", "ಎ")),
        entry("ಓ", "oo", "ಓಡ", "Boat", "⛵", listOf("ಒ", "ಊ", "ಐ")),
        entry("ಕ", "ka", "ಕಾಲು", "Leg", "🦵", listOf("ಅ", "ಗ", "ತ")),
    )

    fun byIndex(index: Int): KannadaAlphabetEntry = all[index.coerceIn(0, all.lastIndex)]

    fun byLetter(letter: String): KannadaAlphabetEntry? =
        all.firstOrNull { it.letter == letter }

    private fun entry(
        letter: String,
        romanization: String,
        exampleWord: String,
        meaning: String,
        emoji: String,
        distractors: List<String>
    ): KannadaAlphabetEntry = KannadaAlphabetEntry(
        letter = letter,
        romanization = romanization,
        exampleWord = exampleWord,
        meaning = meaning,
        emoji = emoji,
        quizDistractors = distractors
    )
}
