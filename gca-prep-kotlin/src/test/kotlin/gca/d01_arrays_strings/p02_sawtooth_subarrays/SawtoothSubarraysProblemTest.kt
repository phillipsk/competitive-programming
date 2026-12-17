package gca.d01_arrays_strings.p02_sawtooth_subarrays

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class SawtoothSubarraysProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(4L, SawtoothSubarraysProblem.solve(intArrayOf(9, 8, 7, 6, 5)))
        assertEquals(10L, SawtoothSubarraysProblem.solve(intArrayOf(1, 2, 1, 2, 1)))
        assertEquals(0L, SawtoothSubarraysProblem.solve(intArrayOf(10, 10, 10)))
        assertEquals(0L, SawtoothSubarraysProblem.solve(intArrayOf(42)))
        assertEquals(0L, SawtoothSubarraysProblem.solve(intArrayOf()))
        assertEquals(4L, SawtoothSubarraysProblem.solve(intArrayOf(1, 3, 3, 2, 4)))
    }
}
