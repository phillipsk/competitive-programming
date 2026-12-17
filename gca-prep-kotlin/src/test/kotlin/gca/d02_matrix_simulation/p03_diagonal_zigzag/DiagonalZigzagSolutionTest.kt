package gca.d02_matrix_simulation.p03_diagonal_zigzag

import org.junit.jupiter.api.Test
import kotlin.test.assertContentEquals

class DiagonalZigzagSolutionTest {
    @Test
    fun `all permutations match square, rectangular, and single-line matrices`() {
        val cases = listOf(
            emptyArray<IntArray>() to IntArray(0),
            arrayOf(intArrayOf(9)) to intArrayOf(9),
            arrayOf(intArrayOf(1, 2, 3)) to intArrayOf(1, 2, 3),
            arrayOf(intArrayOf(1), intArrayOf(2), intArrayOf(3)) to intArrayOf(1, 2, 3),
            arrayOf(
                intArrayOf(1, 2, 3),
                intArrayOf(4, 5, 6),
                intArrayOf(7, 8, 9)
            ) to intArrayOf(1, 2, 4, 7, 5, 3, 6, 8, 9),
            arrayOf(
                intArrayOf(1, 2, 3, 4),
                intArrayOf(5, 6, 7, 8)
            ) to intArrayOf(1, 2, 5, 6, 3, 4, 7, 8)
        )
        for ((matrix, expected) in cases) {
            assertContentEquals(expected, DiagonalZigzagSolution.practical(matrix))
            assertContentEquals(expected, DiagonalZigzagSolution.idiomatic(matrix))
            assertContentEquals(expected, DiagonalZigzagSolution.optimal(matrix))
        }
    }
}
