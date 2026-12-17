package gca.d01_arrays_strings.p01_neighbor_peaks

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class NeighborPeaksSolutionTest {
    private val cases = listOf(
        intArrayOf() to 0,
        intArrayOf(5) to 1,
        intArrayOf(2, 2, 2) to 0,
        intArrayOf(1, 3, 2, 4, 1) to 2,
        intArrayOf(10, 5, 1) to 1,
        intArrayOf(1, 5, 10) to 1,
        intArrayOf(5, 1, 5, 1, 5) to 3,
        intArrayOf(-5, -1, -3) to 1,
        intArrayOf(Int.MIN_VALUE, Int.MAX_VALUE) to 1
    )

    @Test
    fun `all three permutations match across all cases`() {
        for ((input, expected) in cases) {
            assertEquals(expected, NeighborPeaksSolution.practical(input))
            assertEquals(expected, NeighborPeaksSolution.idiomatic(input))
            assertEquals(expected, NeighborPeaksSolution.optimal(input))
        }
    }
}
