package gca.d04_sliding_window_intervals.p03_max_k_distinct_window

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class MaxKDistinctWindowProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(4, MaxKDistinctWindowProblem.solve(intArrayOf(1, 2, 1, 2, 3), 2))
        assertEquals(5, MaxKDistinctWindowProblem.solve(intArrayOf(3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4), 2))
        assertEquals(0, MaxKDistinctWindowProblem.solve(intArrayOf(1, 2, 3), 0))
        assertEquals(0, MaxKDistinctWindowProblem.solve(intArrayOf(), 2))
    }
}
