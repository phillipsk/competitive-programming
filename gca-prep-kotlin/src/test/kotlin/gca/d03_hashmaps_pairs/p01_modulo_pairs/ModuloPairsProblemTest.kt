package gca.d03_hashmaps_pairs.p01_modulo_pairs

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class ModuloPairsProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(3L, ModuloPairsProblem.solve(intArrayOf(30, 20, 150, 100, 40), 60))
        assertEquals(3L, ModuloPairsProblem.solve(intArrayOf(60, 60, 60), 60))
        assertEquals(4L, ModuloPairsProblem.solve(intArrayOf(-3, 8, 2, -7), 5))
        assertEquals(0L, ModuloPairsProblem.solve(intArrayOf(5), 5))
    }
}
