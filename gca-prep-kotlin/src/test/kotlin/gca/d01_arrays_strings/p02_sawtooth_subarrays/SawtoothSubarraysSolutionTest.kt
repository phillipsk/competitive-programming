package gca.d01_arrays_strings.p02_sawtooth_subarrays

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class SawtoothSubarraysSolutionTest {
    @Test
    fun `all permutations match standard and edge cases`() {
        val cases = listOf(
            intArrayOf() to 0L,
            intArrayOf(7) to 0L,
            intArrayOf(10, 10, 10) to 0L,
            intArrayOf(9, 8, 7, 6, 5) to 4L,
            intArrayOf(1, 2, 1, 2, 1) to 10L,
            intArrayOf(1, 3, 3, 2, 4) to 4L,
            intArrayOf(-5, 5, -5, 5) to 6L
        )
        for ((input, expected) in cases) {
            assertEquals(expected, SawtoothSubarraysSolution.practical(input))
            assertEquals(expected, SawtoothSubarraysSolution.idiomatic(input))
            assertEquals(expected, SawtoothSubarraysSolution.optimal(input))
        }
    }

    @Test
    fun `optimal handles large alternating input without overflow or quadratic slowdown`() {
        val n = 100_000
        val large = IntArray(n) { if (it % 2 == 0) 1 else 2 }
        val expected = n.toLong() * (n - 1) / 2L
        assertEquals(expected, SawtoothSubarraysSolution.optimal(large))
    }
}
