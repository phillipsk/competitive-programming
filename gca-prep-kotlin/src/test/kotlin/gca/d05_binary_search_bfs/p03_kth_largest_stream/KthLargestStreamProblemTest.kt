package gca.d05_binary_search_bfs.p03_kth_largest_stream

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertContentEquals

@Tag("practice")
class KthLargestStreamProblemTest {
    @Test
    fun `examples and edge cases`() {
        val m = Int.MIN_VALUE
        assertContentEquals(
            intArrayOf(m, m, 4, 4, 4, 5, 5, 8, 8),
            KthLargestStreamProblem.solve(3, intArrayOf(4, 5, 8, 2, 3, 5, 10, 9, 4))
        )
        assertContentEquals(intArrayOf(3, 3, 5), KthLargestStreamProblem.solve(1, intArrayOf(3, 1, 5)))
        assertContentEquals(IntArray(0), KthLargestStreamProblem.solve(2, intArrayOf()))
    }
}
