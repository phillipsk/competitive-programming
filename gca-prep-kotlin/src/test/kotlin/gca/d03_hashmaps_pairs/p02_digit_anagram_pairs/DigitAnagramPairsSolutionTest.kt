package gca.d03_hashmaps_pairs.p02_digit_anagram_pairs

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class DigitAnagramPairsSolutionTest {
    @Test
    fun `all permutations match across standard, zero, and duplicate inputs`() {
        val cases = listOf(
            intArrayOf() to 0L,
            intArrayOf(42) to 0L,
            intArrayOf(0, 0, 0) to 3L,
            intArrayOf(1, 10, 100) to 0L,
            intArrayOf(25, 35, 872, 228, 53, 278, 872) to 4L,
            intArrayOf(1234567890, 987654321, 1029384756) to 1L,
            intArrayOf(1111111111, 1111111111) to 1L
        )
        for ((input, expected) in cases) {
            assertEquals(expected, DigitAnagramPairsSolution.practical(input))
            assertEquals(expected, DigitAnagramPairsSolution.idiomatic(input))
            assertEquals(expected, DigitAnagramPairsSolution.optimal(input))
        }
    }
}
