package gca.d05_binary_search_bfs.p03_kth_largest_stream

import org.junit.jupiter.api.Test
import kotlin.test.assertContentEquals

class KthLargestStreamSolutionTest {
    @Test
    fun `all permutations match across duplicates, negatives, k=1, and invalid k`() {
        val m = Int.MIN_VALUE
        val cases = listOf(
            Triple(2, intArrayOf(), IntArray(0)),
            Triple(0, intArrayOf(1, 2, 3), intArrayOf(m, m, m)),
            Triple(1, intArrayOf(3, 1, 5), intArrayOf(3, 3, 5)),
            Triple(3, intArrayOf(4, 5, 8, 2, 3, 5, 10, 9, 4), intArrayOf(m, m, 4, 4, 4, 5, 5, 8, 8)),
            Triple(2, intArrayOf(-5, -1, -3, -1), intArrayOf(m, -5, -3, -1)),
            Triple(5, intArrayOf(10, 20), intArrayOf(m, m))
        )
        for ((k, nums, expected) in cases) {
            assertContentEquals(expected, KthLargestStreamSolution.practical(k, nums))
            assertContentEquals(expected, KthLargestStreamSolution.idiomatic(k, nums))
            assertContentEquals(expected, KthLargestStreamSolution.optimal(k, nums))
        }
    }
}
