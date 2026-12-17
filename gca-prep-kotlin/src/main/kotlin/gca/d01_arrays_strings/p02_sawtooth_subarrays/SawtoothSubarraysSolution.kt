package gca.d01_arrays_strings.p02_sawtooth_subarrays

/**
 * Domain 1 — P02 Reference Solutions: Sawtooth Subarrays
 */
object SawtoothSubarraysSolution {

    /**
     * Practical approach: expand from each starting index `i` as far as the alternating
     * sign condition holds. Simple to verify, though worst-case quadratic on long streaks.
     *
     * Time: O(N^2) | Space: O(1)
     */
    fun practical(nums: IntArray): Long {
        var total = 0L
        for (start in 0 until nums.size - 1) {
            var prevSign = 0
            for (end in start + 1 until nums.size) {
                val sign = nums[end].compareTo(nums[end - 1])
                if (sign == 0) break
                if (prevSign != 0 && sign == prevSign) break
                total++
                prevSign = sign
            }
        }
        return total
    }

    /**
     * Idiomatic Kotlin approach: fold over consecutive indices while tracking current
     * `(streakLength, lastSign, totalCount)` state cleanly without mutating outer vars.
     *
     * Time: O(N) | Space: O(1) (allocates small state objects per step)
     */
    private data class RunState(val streak: Long = 0L, val prevSign: Int = 0, val total: Long = 0L)

    fun idiomatic(nums: IntArray): Long {
        if (nums.size < 2) return 0L
        return (1 until nums.size).fold(RunState()) { state, i ->
            val sign = nums[i].compareTo(nums[i - 1])
            when {
                sign == 0 -> state.copy(streak = 0L, prevSign = 0)
                state.prevSign != 0 && sign != state.prevSign -> {
                    val nextStreak = state.streak + 1L
                    RunState(nextStreak, sign, state.total + nextStreak)
                }
                else -> RunState(1L, sign, state.total + 1L)
            }
        }.total
    }

    /**
     * Optimal approach: single-pass greedy streak counter in primitive variables.
     * Each step extending a valid alternating run of `k` edges adds `k` new subarrays
     * ending at index `i`, accumulating into a 64-bit `Long` with zero allocations.
     *
     * Time: O(N) | Space: O(1)
     */
    fun optimal(nums: IntArray): Long {
        if (nums.size < 2) return 0L
        var total = 0L
        var streak = 0L
        var prevSign = 0

        for (i in 1 until nums.size) {
            val a = nums[i - 1]
            val b = nums[i]
            val sign = if (b > a) 1 else if (b < a) -1 else 0
            if (sign == 0) {
                streak = 0L
                prevSign = 0
            } else {
                streak = if (prevSign != 0 && sign != prevSign) streak + 1L else 1L
                total += streak
                prevSign = sign
            }
        }
        return total
    }
}
