package gca.d03_hashmaps_pairs.p03_subarray_sum_target

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class SubarraySumTargetSolutionTest {
    @Test
    fun `all permutations match across positives, negatives, zeros, and empty`() {
        val cases = listOf(
            Triple(intArrayOf(), 0, 0),
            Triple(intArrayOf(5), 5, 1),
            Triple(intArrayOf(5), 0, 0),
            Triple(intArrayOf(1, 1, 1), 2, 2),
            Triple(intArrayOf(1, 2, 3), 3, 2),
            Triple(intArrayOf(1, -1, 0), 0, 3),
            Triple(intArrayOf(0, 0, 0, 0), 0, 10),
            Triple(intArrayOf(Int.MAX_VALUE, Int.MAX_VALUE, -Int.MAX_VALUE), Int.MAX_VALUE, 3)
        )
        for ((nums, target, expected) in cases) {
            assertEquals(expected, SubarraySumTargetSolution.practical(nums, target))
            assertEquals(expected, SubarraySumTargetSolution.idiomatic(nums, target))
            assertEquals(expected, SubarraySumTargetSolution.optimal(nums, target))
        }
    }
}
