package gca.d05_binary_search_bfs.p03_kth_largest_stream

/**
 * Domain 5 — Binary Search, Grid BFS & Heaps | P03: K-th Largest in Stream [Q2/Q4 — Medium]
 *
 * Problem:
 * Given a positive integer `k` and an integer array `nums` representing a stream of
 * incoming scores, return an `IntArray` of size `nums.size` where `result[i]` equals
 * the `k`-th largest element among `nums[0..i]`.
 *
 * Rules:
 * - While fewer than `k` elements have been seen (`i + 1 < k`), set `result[i] = Int.MIN_VALUE`.
 * - If `k <= 0`, return `IntArray(nums.size) { Int.MIN_VALUE }`.
 * - Duplicates count as separate positions (e.g., 2nd largest of `[5, 5, 2]` is `5`).
 *
 * Examples:
 * - `k = 3, nums = [4, 5, 8, 2, 3, 5, 10, 9, 4]` ->
 *   `[MIN, MIN, 4, 4, 4, 5, 5, 8, 8]`
 * - `k = 1, nums = [3, 1, 5]` -> `[3, 3, 5]`
 *
 * Target Complexity:
 * - Time: O(N log K)
 * - Space: O(K) extra
 */
object KthLargestStreamProblem {
    fun solve(k: Int, nums: IntArray): IntArray {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(4, 5, 8, 2, 3, 5, 10, 9, 4)
    println(KthLargestStreamProblem.solve(3, sample).contentToString())
}
