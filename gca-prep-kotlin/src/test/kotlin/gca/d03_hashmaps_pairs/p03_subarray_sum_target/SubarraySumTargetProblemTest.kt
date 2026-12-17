package gca.d03_hashmaps_pairs.p03_subarray_sum_target

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class SubarraySumTargetProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(2, SubarraySumTargetProblem.solve(intArrayOf(1, 1, 1), 2))
        assertEquals(2, SubarraySumTargetProblem.solve(intArrayOf(1, 2, 3), 3))
        assertEquals(3, SubarraySumTargetProblem.solve(intArrayOf(1, -1, 0), 0))
        assertEquals(0, SubarraySumTargetProblem.solve(intArrayOf(), 0))
    }
}
