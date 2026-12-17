package gca.d04_sliding_window_intervals.p01_longest_unique_window

/**
 * Domain 4 — Sliding Window & Intervals | P01: Longest Unique Substring [Q2/Q4 — Medium]
 *
 * Problem:
 * Given a string `s`, return the length of the longest contiguous substring that
 * contains no duplicate characters.
 *
 * Examples:
 * - `"abcabcbb"` -> `3` (`"abc"`)
 * - `"bbbbb"` -> `1` (`"b"`)
 * - `"pwwkew"` -> `3` (`"wke"`)
 * - `""` -> `0`
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(min(N, AlphabetSize))
 */
object LongestUniqueWindowProblem {
    fun solve(s: String): Int {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    println("Longest unique in 'pwwkew' = ${LongestUniqueWindowProblem.solve("pwwkew")}")
}
