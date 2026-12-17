package gca.d05_binary_search_bfs.p01_ribbon_cutting

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class RibbonCuttingProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(5, RibbonCuttingProblem.solve(intArrayOf(9, 7, 5), 3L))
        assertEquals(4, RibbonCuttingProblem.solve(intArrayOf(7, 5, 9), 4L))
        assertEquals(0, RibbonCuttingProblem.solve(intArrayOf(5, 7, 9), 22L))
        assertEquals(0, RibbonCuttingProblem.solve(intArrayOf(), 1L))
    }
}
