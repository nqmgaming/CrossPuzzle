package com.nqmgaming.crosspuzzle

class PuzzleCore {
    fun evaluateGuess(target: String, guess: String): List<LetterResult> {
        return guess.mapIndexed { index, char ->
            when {
                char == target.getOrNull(index) -> LetterResult.CORRECT
                target.contains(char) -> LetterResult.PRESENT
                else -> LetterResult.ABSENT
            }
        }
    }
}