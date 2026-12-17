package gca.d03_hashmaps_pairs.p01_modulo_pairs

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class ModuloPairsSolutionTest {
    @Test
    fun `all permutations match across positives, negatives, and overflow-safe values`() {
        val cases = listOf(
            Triple(intArrayOf(), 5, 0L),
            Triple(intArrayOf(5), 5, 0L),
            Triple(intArrayOf(30, 20, 150, 100, 40), 60, 3L),
            Triple(intArrayOf(60, 60, 60), 60, 3L),
            Triple(intArrayOf(-3, 8, 2, -7), 5, 4L),
            Triple(intArrayOf(0, 0, 2, 2, 4), 4, 4L),
            Triple(intArrayOf(Int.MAX_VALUE, 1, Int.MAX_VALUE - 1), 2, 1L)
        )
        for ((nums, k, expected) in cases) {
            assertEquals(expected, ModuloPairsSolution.practical(nums, k))
            assertEquals(expected, ModuloPairsSolution.idiomatic(nums, k))
            assertEquals(expected, ModuloPairsSolution.optimal(nums, k))
        }
    }

    @Test
    fun `optimal handles large input and huge k without overflow`() {
        val large = IntArray(100_000) { 60 }
        val expected = 100_000L * 99_999L / 2L
        assertEquals(expected, ModuloPairsSolution.optimal(large, 60))
        assertEquals(1L, ModuloPairsSolution.optimal(intArrayOf(1, 999_999_999), 1_000_000_000))
    }
}
