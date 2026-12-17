package gca.d04_sliding_window_intervals.p03_max_k_distinct_window

/**
 * Domain 4 — Sliding Window & Intervals | P03: Longest Window With At Most K Distinct [Q4 — Medium]
 *
 * Problem:
 * Given an integer array `nums` and an integer `k`, return the length of the longest
 * contiguous subarray containing at most `k` distinct integer values.
 *
 * Rules:
 * - If `k <= 0` or `nums.isEmpty()`, return `0`.
 * - If the number of distinct elements in `nums` is <= `k`, return `nums.size`.
 *
 * Examples:
 * - `nums = [1, 2, 1, 2, 3], k = 2` -> `4` (`[1, 2, 1, 2]`)
 * - `nums = [3, 3, 3, 1, 2, 1, 1, 2, 3, 3, 4], k = 2` -> `5` (`[1, 2, 1, 1, 2]`)
 * - `nums = [1, 2, 3], k = 0` -> `0`
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(K)
 */
object MaxKDistinctWindowProblem {
    fun solve(nums: IntArray, k: Int): Int {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(1, 2, 1, 2, 3)
    println("Max length with <= 2 distinct = ${MaxKDistinctWindowProblem.solve(sample, 2)}")
}
