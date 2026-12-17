package gca.d04_sliding_window_intervals.p03_max_k_distinct_window

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MaxKDistinctWindowSolutionTest {
    @Test
    fun `all permutations match across edge and multi-distinct cases`() {
        val cases = listOf(
            Triple(intArrayOf(), 2, 0),
            Triple(intArrayOf(1, 2, 3), 0, 0),
            Triple(intArrayOf(1, 2, 3), -1, 0),
            Triple(intArrayOf(7), 1, 1),
            Triple(intArrayOf(1, 2, 1, 2, 3), 2, 4),
            Triple(intArrayOf(3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4), 2, 5),
            Triple(intArrayOf(1, 2, 3, 4), 10, 4),
            Triple(intArrayOf(-1, -2, -1, -3, -3), 2, 3)
        )
        for ((nums, k, expected) in cases) {
            assertEquals(expected, MaxKDistinctWindowSolution.practical(nums, k))
            assertEquals(expected, MaxKDistinctWindowSolution.idiomatic(nums, k))
            assertEquals(expected, MaxKDistinctWindowSolution.optimal(nums, k))
        }
    }
}
