package gca.d01_arrays_strings.p02_sawtooth_subarrays

/**
 * Domain 1 — Arrays & Strings | P02: Sawtooth Subarrays [Q2/Q4 — Medium]
 *
 * Problem:
 * A contiguous subarray of length >= 2 is a "sawtooth" sequence if every pair of
 * consecutive elements alternates between strictly increasing and strictly decreasing
 * (i.e. `a < b > c < d ...` or `a > b < c > d ...`). Equal adjacent values break the
 * sawtooth property.
 *
 * Given an integer array `nums`, return the total number of contiguous sawtooth
 * subarrays as a `Long`.
 *
 * Examples:
 * - `[9, 8, 7, 6, 5]` -> `4L` (pairs `[9,8], [8,7], [7,6], [6,5]`)
 * - `[1, 2, 1, 2, 1]` -> `10L` (all 10 subarrays of length >= 2)
 * - `[10, 10, 10]` -> `0L`
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(1)
 * (Note: result can reach N*(N-1)/2, exceeding 32-bit Int for N = 100,000.)
 */
object SawtoothSubarraysProblem {
    fun solve(nums: IntArray): Long {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(1, 2, 1, 2, 1)
    println("Sawtooth count = ${SawtoothSubarraysProblem.solve(sample)}")
}
