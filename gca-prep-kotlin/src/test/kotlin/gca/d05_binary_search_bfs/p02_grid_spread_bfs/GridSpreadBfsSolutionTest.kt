package gca.d05_binary_search_bfs.p02_grid_spread_bfs

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class GridSpreadBfsSolutionTest {
    @Test
    fun `all permutations match across multi-source, unreachable, and empty boards`() {
        val cases = listOf(
            emptyArray<IntArray>() to 0,
            arrayOf(intArrayOf(0, 2)) to 0,
            arrayOf(intArrayOf(1)) to -1,
            arrayOf(
                intArrayOf(2, 1, 1),
                intArrayOf(1, 1, 0),
                intArrayOf(0, 1, 1)
            ) to 4,
            arrayOf(
                intArrayOf(2, 1, 1),
                intArrayOf(0, 1, 1),
                intArrayOf(1, 0, 1)
            ) to -1,
            arrayOf(
                intArrayOf(2, 1, 1, 1, 2)
            ) to 2
        )
        for ((grid, expected) in cases) {
            assertEquals(expected, GridSpreadBfsSolution.practical(grid))
            assertEquals(expected, GridSpreadBfsSolution.idiomatic(grid))
            assertEquals(expected, GridSpreadBfsSolution.optimal(grid))
        }
    }
}
