package gca.d02_matrix_simulation.p01_spiral_boundary

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class SpiralBoundaryProblemTest {
    @Test
    fun `examples and edge cases`() {
        val sq = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9)
        )
        assertEquals(listOf(1, 2, 3, 6, 9, 8, 7, 4, 5), SpiralBoundaryProblem.solve(sq))
        assertEquals(emptyList(), SpiralBoundaryProblem.solve(emptyArray()))
        assertEquals(listOf(1, 2, 3, 4), SpiralBoundaryProblem.solve(arrayOf(intArrayOf(1, 2, 3, 4))))
    }
}
