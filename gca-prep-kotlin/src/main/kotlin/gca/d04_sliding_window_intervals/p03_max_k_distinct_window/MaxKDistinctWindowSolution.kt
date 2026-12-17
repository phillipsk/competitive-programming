package gca.d04_sliding_window_intervals.p03_max_k_distinct_window

/**
 * Domain 4 — P03 Reference Solutions: Longest Window With At Most K Distinct
 */
object MaxKDistinctWindowSolution {

    /**
     * Practical approach: two-pointer sliding window backed by a `HashMap<Int, Int>`
     * frequency map, removing keys when their count hits zero so `counts.size` equals
     * the distinct count in `[left..right]`.
     *
     * Time: O(N) | Space: O(K)
     */
    fun practical(nums: IntArray, k: Int): Int {
        if (k <= 0 || nums.isEmpty()) return 0
        val counts = HashMap<Int, Int>()
        var left = 0
        var best = 0

        for (right in nums.indices) {
            val v = nums[right]
            counts[v] = counts.getOrDefault(v, 0) + 1
            while (counts.size > k) {
                val lv = nums[left]
                val next = counts.getValue(lv) - 1
                if (next == 0) counts.remove(lv) else counts[lv] = next
                left++
            }
            best = maxOf(best, right - left + 1)
        }
        return best
    }

    /**
     * Idiomatic Kotlin approach: same O(N) sliding window using `merge` to increment and
     * auto-remove zero entries cleanly.
     *
     * Time: O(N) | Space: O(K)
     */
    fun idiomatic(nums: IntArray, k: Int): Int {
        if (k <= 0 || nums.isEmpty()) return 0
        val counts = HashMap<Int, Int>()
        var left = 0
        return nums.indices.maxOf { right ->
            counts.merge(nums[right], 1, Int::plus)
            while (counts.size > k) {
                counts.compute(nums[left]) { _, c -> if (c == null || c <= 1) null else c - 1 }
                left++
            }
            right - left + 1
        }
    }

    /**
     * Optimal approach: non-shrinking sliding window (`best` never shrinks, only slides or
     * grows by 1 per step) paired with a `distinct` counter so `HashMap.remove` is never
     * called—only integer slot updates in the map.
     *
     * Time: O(N) | Space: O(min(N, U)) where U is unique values
     */
    fun optimal(nums: IntArray, k: Int): Int {
        if (k <= 0 || nums.isEmpty()) return 0
        val freq = HashMap<Int, Int>(minOf(nums.size, k * 2 + 1))
        var left = 0
        var distinct = 0

        for (right in nums.indices) {
            val rVal = nums[right]
            val rCount = freq.getOrDefault(rVal, 0)
            if (rCount == 0) distinct++
            freq[rVal] = rCount + 1

            if (distinct > k) {
                val lVal = nums[left]
                val lNext = freq.getValue(lVal) - 1
                freq[lVal] = lNext
                if (lNext == 0) distinct--
                left++
            }
        }
        return nums.size - left
    }
}
