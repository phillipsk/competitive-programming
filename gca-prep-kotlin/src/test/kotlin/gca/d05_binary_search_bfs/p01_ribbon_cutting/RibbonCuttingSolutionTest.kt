package gca.d05_binary_search_bfs.p01_ribbon_cutting

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class RibbonCuttingSolutionTest {
    @Test
    fun `all permutations match across standard and boundary cases`() {
        val cases = listOf(
            Triple(intArrayOf(), 1L, 0),
            Triple(intArrayOf(5, 7, 9), 0L, 0),
            Triple(intArrayOf(9, 7, 5), 3L, 5),
            Triple(intArrayOf(7, 5, 9), 4L, 4),
            Triple(intArrayOf(5, 7, 9), 22L, 0),
            Triple(intArrayOf(5, 7, 9), 21L, 1),
            Triple(intArrayOf(10, 10, 10), 1L, 10)
        )
        for ((ribbons, k, expected) in cases) {
            assertEquals(expected, RibbonCuttingSolution.practical(ribbons, k))
            assertEquals(expected, RibbonCuttingSolution.idiomatic(ribbons, k))
            assertEquals(expected, RibbonCuttingSolution.optimal(ribbons, k))
        }
    }

    @Test
    fun `optimal and idiomatic handle huge ribbon lengths in logarithmic time`() {
        val huge = intArrayOf(1_000_000_000, 1_000_000_000, 500_000_000)
        assertEquals(500_000_000, RibbonCuttingSolution.idiomatic(huge, 5L))
        assertEquals(500_000_000, RibbonCuttingSolution.optimal(huge, 5L))
    }
}
