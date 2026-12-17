package gca.d01_arrays_strings.p01_neighbor_peaks

/**
 * Domain 1 — P01 Reference Solutions: Neighbor Peaks
 */
object NeighborPeaksSolution {

    /**
     * Practical approach: direct index loop with explicit left/right boundary flags.
     * Easy to write cleanly under timer pressure with zero risk of IndexOutOfBoundsException.
     *
     * Time: O(N) | Space: O(1)
     */
    fun practical(nums: IntArray): Int {
        if (nums.isEmpty()) return 0
        var peaks = 0
        for (i in nums.indices) {
            val greaterThanLeft = i == 0 || nums[i] > nums[i - 1]
            val greaterThanRight = i == nums.lastIndex || nums[i] > nums[i + 1]
            if (greaterThanLeft && greaterThanRight) {
                peaks++
            }
        }
        return peaks
    }

    /**
     * Idiomatic Kotlin approach: `indices.count { ... }` expression.
     * Very readable and concise, though lambda capture over primitives can add slight overhead.
     *
     * Time: O(N) | Space: O(1)
     */
    fun idiomatic(nums: IntArray): Int =
        nums.indices.count { i ->
            (i == 0 || nums[i] > nums[i - 1]) &&
                (i == nums.lastIndex || nums[i] > nums[i + 1])
        }

    /**
     * Optimal approach: single-pass primitive loop handling size <= 1 early and avoiding
     * extra checks in the interior loop (indexes `1 until lastIndex`).
     * Zero allocations and minimal branch checks for large arrays.
     *
     * Time: O(N) | Space: O(1)
     */
    fun optimal(nums: IntArray): Int {
        val n = nums.size
        if (n == 0) return 0
        if (n == 1) return 1

        var peaks = 0
        if (nums[0] > nums[1]) peaks++
        for (i in 1 until n - 1) {
            val cur = nums[i]
            if (cur > nums[i - 1] && cur > nums[i + 1]) {
                peaks++
            }
        }
        if (nums[n - 1] > nums[n - 2]) peaks++
        return peaks
    }
}
