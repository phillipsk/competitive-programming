package gca.d02_matrix_simulation.p03_diagonal_zigzag

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertContentEquals

@Tag("practice")
class DiagonalZigzagProblemTest {
    @Test
    fun `examples and edge cases`() {
        val sq = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6),
            intArrayOf(7, 8, 9)
        )
        assertContentEquals(intArrayOf(1, 2, 4, 7, 5, 3, 6, 8, 9), DiagonalZigzagProblem.solve(sq))
        assertContentEquals(IntArray(0), DiagonalZigzagProblem.solve(emptyArray()))
    }
}
