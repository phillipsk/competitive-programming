package gca.d02_matrix_simulation.p02_gravity_collapse

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class GravityCollapseProblemTest {
    @Test
    fun `examples and obstacle blocks`() {
        val input = arrayOf(
            charArrayOf('#', '.', '*'),
            charArrayOf('.', '#', '.'),
            charArrayOf('*', '.', '#'),
            charArrayOf('.', '.', '.')
        )
        val expected = listOf("..*", "#..", "*..", ".##")
        val actual = GravityCollapseProblem.solve(input).map { it.concatToString() }
        assertEquals(expected, actual)
    }
}
