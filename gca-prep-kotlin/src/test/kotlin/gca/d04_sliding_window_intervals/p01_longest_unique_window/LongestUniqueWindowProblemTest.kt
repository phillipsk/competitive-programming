package gca.d04_sliding_window_intervals.p01_longest_unique_window

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class LongestUniqueWindowProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(3, LongestUniqueWindowProblem.solve("abcabcbb"))
        assertEquals(1, LongestUniqueWindowProblem.solve("bbbbb"))
        assertEquals(3, LongestUniqueWindowProblem.solve("pwwkew"))
        assertEquals(0, LongestUniqueWindowProblem.solve(""))
        assertEquals(2, LongestUniqueWindowProblem.solve("abba"))
    }
}
