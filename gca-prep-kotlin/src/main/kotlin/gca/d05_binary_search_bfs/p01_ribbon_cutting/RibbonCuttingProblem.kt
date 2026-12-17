package gca.d05_binary_search_bfs.p01_ribbon_cutting

/**
 * Domain 5 — Binary Search, Grid BFS & Heaps | P01: Cutting Ribbons [Q4 — Medium]
 *
 * Problem:
 * You are given an integer array `ribbons`, where `ribbons[i]` is the length of the
 * `i`-th ribbon, and a positive target count `k: Long`. You may cut any ribbon into
 * segments of positive integer length `L` and discard leftovers, but you cannot glue
 * segments together.
 *
 * Return the **maximum integer length** `L` such that you can obtain at least `k`
 * ribbons of length `L`. If it is impossible to obtain `k` ribbons of length >= 1,
 * return `0`.
 *
 * Examples:
 * - `ribbons = [9, 7, 5], k = 3L` -> `5` (cut `[5]` from 9, `[5]` from 7, `[5]` from 5)
 * - `ribbons = [7, 5, 9], k = 4L` -> `4` (`7/4 + 5/4 + 9/4 = 1 + 1 + 2 = 4`)
 * - `ribbons = [5, 7, 9], k = 22L` -> `0` (total length is 21 < 22)
 *
 * Target Complexity:
 * - Time: O(N log(max(ribbons)))
 * - Space: O(1)
 */
object RibbonCuttingProblem {
    fun solve(ribbons: IntArray, k: Long): Int {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(7, 5, 9)
    println("Max length for k=4 is ${RibbonCuttingProblem.solve(sample, 4L)}")
}
