package gca.d04_sliding_window_intervals.p02_merge_time_windows

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MergeTimeWindowsSolutionTest {
    private fun toPairs(arr: Array<IntArray>) = arr.map { it[0] to it[1] }

    @Test
    fun `all permutations match across unsorted, touching, nested, and empty inputs`() {
        val cases = listOf(
            emptyArray<IntArray>() to emptyList(),
            arrayOf(intArrayOf(3, 5)) to listOf(3 to 5),
            arrayOf(intArrayOf(1, 3), intArrayOf(2, 6), intArrayOf(8, 10), intArrayOf(15, 18)) to
                listOf(1 to 6, 8 to 10, 15 to 18),
            arrayOf(intArrayOf(1, 4), intArrayOf(4, 5)) to listOf(1 to 5),
            arrayOf(intArrayOf(5, 7), intArrayOf(1, 3), intArrayOf(2, 6)) to listOf(1 to 7),
            arrayOf(intArrayOf(1, 10), intArrayOf(2, 3), intArrayOf(4, 8)) to listOf(1 to 10),
            arrayOf(intArrayOf(-10, -2), intArrayOf(-5, 0), intArrayOf(1, 3)) to listOf(-10 to 0, 1 to 3)
        )
        for ((input, expected) in cases) {
            assertEquals(expected, toPairs(MergeTimeWindowsSolution.practical(input)))
            assertEquals(expected, toPairs(MergeTimeWindowsSolution.idiomatic(input)))
            assertEquals(expected, toPairs(MergeTimeWindowsSolution.optimal(input)))
        }
    }
}
