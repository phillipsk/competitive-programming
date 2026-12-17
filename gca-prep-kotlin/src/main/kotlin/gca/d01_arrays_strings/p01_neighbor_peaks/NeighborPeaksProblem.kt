package gca.d01_arrays_strings.p01_neighbor_peaks

/**
 * Domain 1 — Arrays & Strings | P01: Neighbor Peaks [Q1 — Easy]
 *
 * Problem:
 * Given an integer array `nums`, return the count of indices `i` whose value is strictly
 * greater than all existing immediate neighbors (`nums[i - 1]` if `i > 0`, and
 * `nums[i + 1]` if `i < nums.lastIndex`).
 *
 * Rules:
 * - An empty array has `0` peaks.
 * - A single-element array has `1` peak (it has no neighbors to beat).
 *
 * Examples:
 * - `[1, 3, 2, 4, 1]` -> `2` (indices 1 and 3: values 3 and 4)
 * - `[5]` -> `1`
 * - `[2, 2, 2]` -> `0` (must be strictly greater)
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(1)
 */
object NeighborPeaksProblem {
    fun solve(nums: IntArray): Int {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(1, 3, 2, 4, 1)
    println("Neighbor peaks in ${sample.contentToString()} = ${NeighborPeaksProblem.solve(sample)}")
}
