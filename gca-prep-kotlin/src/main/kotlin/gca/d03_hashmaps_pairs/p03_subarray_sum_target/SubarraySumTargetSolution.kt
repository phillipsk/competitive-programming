package gca.d03_hashmaps_pairs.p03_subarray_sum_target

/**
 * Domain 3 — P03 Reference Solutions: Subarray Sum Equals Target
 */
object SubarraySumTargetSolution {

    /**
     * Practical approach: nested loop accumulating running sum from each start index `i`
     * in a 64-bit `Long`. Good brute-force fallback to capture partial credit before
     * optimizing if pressed for time.
     *
     * Time: O(N^2) | Space: O(1)
     */
    fun practical(nums: IntArray, target: Int): Int {
        var count = 0
        val want = target.toLong()
        for (start in nums.indices) {
            var sum = 0L
            for (end in start until nums.size) {
                sum += nums[end]
                if (sum == want) count++
            }
        }
        return count
    }

    /**
     * Idiomatic Kotlin approach: `runningFold` to produce prefix sums, then fold through
     * a frequency map. Expressive functional pipeline at the cost of a prefix `List<Long>`.
     *
     * Time: O(N) | Space: O(N)
     */
    fun idiomatic(nums: IntArray, target: Int): Int {
        val seen = HashMap<Long, Int>()
        val want = target.toLong()
        var count = 0
        for (prefix in nums.asSequence().runningFold(0L) { acc, x -> acc + x }) {
            count += seen.getOrDefault(prefix - want, 0)
            seen[prefix] = seen.getOrDefault(prefix, 0) + 1
        }
        return count
    }

    /**
     * Optimal approach: single-pass prefix sum with `HashMap<Long, Int>` seeded with
     * `seen[0L] = 1`. Uses `Long` for prefix sums so large element values never overflow,
     * and allocates only the frequency map.
     *
     * Time: O(N) | Space: O(N)
     */
    fun optimal(nums: IntArray, target: Int): Int {
        val seen = HashMap<Long, Int>(nums.size + 1)
        seen[0L] = 1
        var prefix = 0L
        var count = 0
        val want = target.toLong()

        for (x in nums) {
            prefix += x
            count += seen.getOrDefault(prefix - want, 0)
            seen[prefix] = seen.getOrDefault(prefix, 0) + 1
        }
        return count
    }
}
