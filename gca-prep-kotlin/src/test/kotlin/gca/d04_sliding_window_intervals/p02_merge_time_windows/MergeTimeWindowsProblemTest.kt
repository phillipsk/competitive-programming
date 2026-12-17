package gca.d04_sliding_window_intervals.p02_merge_time_windows

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class MergeTimeWindowsProblemTest {
    private fun toPairs(arr: Array<IntArray>) = arr.map { it[0] to it[1] }

    @Test
    fun `examples and edge cases`() {
        val input = arrayOf(intArrayOf(1, 3), intArrayOf(2, 6), intArrayOf(8, 10), intArrayOf(15, 18))
        assertEquals(listOf(1 to 6, 8 to 10, 15 to 18), toPairs(MergeTimeWindowsProblem.solve(input)))
        assertEquals(listOf(1 to 5), toPairs(MergeTimeWindowsProblem.solve(arrayOf(intArrayOf(1, 4), intArrayOf(4, 5)))))
        assertEquals(emptyList(), toPairs(MergeTimeWindowsProblem.solve(emptyArray())))
    }
}
