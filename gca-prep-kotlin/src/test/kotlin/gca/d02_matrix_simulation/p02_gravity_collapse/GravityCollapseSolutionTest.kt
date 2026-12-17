package gca.d02_matrix_simulation.p02_gravity_collapse

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class GravityCollapseSolutionTest {
    private fun toStrings(grid: Array<CharArray>) = grid.map { it.concatToString() }

    @Test
    fun `all permutations match across obstacles, empty, and full columns`() {
        val cases = listOf(
            emptyArray<CharArray>() to emptyList(),
            arrayOf(charArrayOf('.')) to listOf("."),
            arrayOf(
                charArrayOf('#', '.', '*'),
                charArrayOf('.', '#', '.'),
                charArrayOf('*', '.', '#'),
                charArrayOf('.', '.', '.')
            ) to listOf("..*", "#..", "*..", ".##"),
            arrayOf(
                charArrayOf('#', '#'),
                charArrayOf('#', '.'),
                charArrayOf('*', '.'),
                charArrayOf('#', '#')
            ) to listOf("#.", "#.", "*#", "##")
        )
        for ((input, expected) in cases) {
            assertEquals(expected, toStrings(GravityCollapseSolution.practical(input)))
            assertEquals(expected, toStrings(GravityCollapseSolution.idiomatic(input)))
            assertEquals(expected, toStrings(GravityCollapseSolution.optimal(input)))
        }
    }
}
