package gca.d04_sliding_window_intervals.p02_merge_time_windows

/**
 * Domain 4 — Sliding Window & Intervals | P02: Merge Time Windows [Q2/Q4 — Medium]
 *
 * Problem:
 * Given an array of closed intervals `intervals`, where `intervals[i] = intArrayOf(start, end)`
 * with `start <= end`, merge all overlapping or touching intervals (`next.start <= cur.end`)
 * and return the merged non-overlapping intervals sorted by `start` ascending.
 *
 * Do not mutate the caller's input intervals.
 *
 * Examples:
 * - `[[1,3], [2,6], [8,10], [15,18]]` -> `[[1,6], [8,10], [15,18]]`
 * - `[[1,4], [4,5]]` -> `[[1,5]]`
 * - `[[5,7], [1,3], [2,6]]` -> `[[1,7]]`
 *
 * Target Complexity:
 * - Time: O(N log N)
 * - Space: O(N) for sorted/output intervals
 */
object MergeTimeWindowsProblem {
    fun solve(intervals: Array<IntArray>): Array<IntArray> {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = arrayOf(intArrayOf(1, 3), intArrayOf(2, 6), intArrayOf(8, 10), intArrayOf(15, 18))
    println(MergeTimeWindowsProblem.solve(sample).joinToString { "[${it[0]},${it[1]}]" })
}
