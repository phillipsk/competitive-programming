package gca.d04_sliding_window_intervals.p01_longest_unique_window

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class LongestUniqueWindowSolutionTest {
    @Test
    fun `all permutations match across standard, palindrome, and unicode cases`() {
        val cases = listOf(
            "" to 0,
            "a" to 1,
            "bbbbb" to 1,
            "abcabcbb" to 3,
            "pwwkew" to 3,
            "abba" to 2,
            "dvdf" to 3,
            "αβγαβδ" to 4
        )
        for ((input, expected) in cases) {
            assertEquals(expected, LongestUniqueWindowSolution.practical(input))
            assertEquals(expected, LongestUniqueWindowSolution.idiomatic(input))
            assertEquals(expected, LongestUniqueWindowSolution.optimal(input))
        }
    }
}
