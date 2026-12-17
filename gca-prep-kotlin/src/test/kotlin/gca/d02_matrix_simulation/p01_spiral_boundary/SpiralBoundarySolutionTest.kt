package gca.d02_matrix_simulation.p01_spiral_boundary

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class SpiralBoundarySolutionTest {
    @Test
    fun `all permutations match square, rectangular, and degenerate matrices`() {
        val cases = listOf(
            emptyArray<IntArray>() to emptyList(),
            arrayOf(intArrayOf()) to emptyList(),
            arrayOf(intArrayOf(42)) to listOf(42),
            arrayOf(intArrayOf(1, 2, 3, 4)) to listOf(1, 2, 3, 4),
            arrayOf(intArrayOf(1), intArrayOf(2), intArrayOf(3)) to listOf(1, 2, 3),
            arrayOf(
                intArrayOf(1, 2, 3),
                intArrayOf(4, 5, 6),
                intArrayOf(7, 8, 9)
            ) to listOf(1, 2, 3, 6, 9, 8, 7, 4, 5),
            arrayOf(
                intArrayOf(1, 2, 3, 4),
                intArrayOf(5, 6, 7, 8),
                intArrayOf(9, 10, 11, 12)
            ) to listOf(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7)
        )
        for ((matrix, expected) in cases) {
            assertEquals(expected, SpiralBoundarySolution.practical(matrix))
            assertEquals(expected, SpiralBoundarySolution.idiomatic(matrix))
            assertEquals(expected, SpiralBoundarySolution.optimal(matrix))
        }
    }
}
