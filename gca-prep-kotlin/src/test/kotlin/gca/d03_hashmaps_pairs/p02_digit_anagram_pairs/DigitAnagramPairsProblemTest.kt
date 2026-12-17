package gca.d03_hashmaps_pairs.p02_digit_anagram_pairs

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class DigitAnagramPairsProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(4L, DigitAnagramPairsProblem.solve(intArrayOf(25, 35, 872, 228, 53, 278, 872)))
        assertEquals(0L, DigitAnagramPairsProblem.solve(intArrayOf(1, 10, 100)))
        assertEquals(3L, DigitAnagramPairsProblem.solve(intArrayOf(0, 0, 0)))
        assertEquals(0L, DigitAnagramPairsProblem.solve(intArrayOf()))
    }
}
