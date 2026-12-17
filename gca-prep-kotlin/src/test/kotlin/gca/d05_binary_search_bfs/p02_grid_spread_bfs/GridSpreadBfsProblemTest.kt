package gca.d05_binary_search_bfs.p02_grid_spread_bfs

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class GridSpreadBfsProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(
            4,
            GridSpreadBfsProblem.solve(
                arrayOf(
                    intArrayOf(2, 1, 1),
                    intArrayOf(1, 1, 0),
                    intArrayOf(0, 1, 1)
                )
            )
        )
        assertEquals(
            -1,
            GridSpreadBfsProblem.solve(
                arrayOf(
                    intArrayOf(2, 1, 1),
                    intArrayOf(0, 1, 1),
                    intArrayOf(1, 0, 1)
                )
            )
        )
        assertEquals(0, GridSpreadBfsProblem.solve(arrayOf(intArrayOf(0, 2))))
    }
}
