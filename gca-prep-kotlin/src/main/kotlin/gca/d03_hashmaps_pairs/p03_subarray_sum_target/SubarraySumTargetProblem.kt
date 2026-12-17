package gca.d03_hashmaps_pairs.p03_subarray_sum_target

/**
 * Domain 3 — HashMaps & Pairs | P03: Subarray Sum Equals Target [Q4 — Medium]
 *
 * Problem:
 * Given an integer array `nums` (which may include negative values, zeros, and positives)
 * and an integer `target`, return the total number of non-empty contiguous subarrays whose
 * elements sum to `target`.
 *
 * Note: Because `nums` can contain negative numbers and zeros, a sliding window is NOT
 * valid—use prefix sums + frequency tracking.
 *
 * Examples:
 * - `nums = [1, 1, 1], target = 2` -> `2` (`[1,1]` at indices 0..1 and 1..2)
 * - `nums = [1, 2, 3], target = 3` -> `2` (`[1,2]` and `[3]`)
 * - `nums = [1, -1, 0], target = 0` -> `3` (`[1,-1]`, `[0]`, `[1,-1,0]`)
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(N)
 */
object SubarraySumTargetProblem {
    fun solve(nums: IntArray, target: Int): Int {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(1, -1, 0)
    println("Subarrays summing to 0 = ${SubarraySumTargetProblem.solve(sample, 0)}")
}
