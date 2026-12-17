package gca.d03_hashmaps_pairs.p01_modulo_pairs

/**
 * Domain 3 — P01 Reference Solutions: Modulo Complement Pairs
 */
object ModuloPairsSolution {

    /**
     * Practical approach: brute-force nested pair check using `Long` addition to avoid
     * 32-bit overflow. Easy to verify small test cases, but triggers TLE for large N.
     *
     * Time: O(N^2) | Space: O(1)
     */
    fun practical(nums: IntArray, k: Int): Long {
        var pairs = 0L
        for (i in nums.indices) {
            for (j in i + 1 until nums.size) {
                if ((nums[i].toLong() + nums[j].toLong()) % k == 0L) {
                    pairs++
                }
            }
        }
        return pairs
    }

    /**
     * Idiomatic Kotlin approach: normalize every element to `0 until k`, group counts with
     * `groupingBy { ... }.eachCount()`, and compute combination pairs `c * (c - 1) / 2` and
     * complementary bucket products `c1 * c2`.
     *
     * Time: O(N + K) | Space: O(min(N, K))
     */
    fun idiomatic(nums: IntArray, k: Int): Long {
        if (nums.size < 2) return 0L
        val freq = nums.asSequence()
            .map { ((it % k) + k) % k }
            .groupingBy { it }
            .eachCount()

        val c0 = (freq[0] ?: 0).toLong()
        var pairs = c0 * (c0 - 1L) / 2L
        for (r in 1..k / 2) {
            val countR = (freq[r] ?: 0).toLong()
            if (countR == 0L) continue
            pairs += if (r * 2 == k) {
                countR * (countR - 1L) / 2L
            } else {
                countR * (freq[k - r] ?: 0).toLong()
            }
        }
        return pairs
    }

    /**
     * Optimal approach: single-pass complement frequency map (with an unboxed `LongArray`
     * when `k <= 100_000`, falling back to `HashMap` for huge `k`).
     * Normalizes negative remainders safely and accumulates into `Long` with minimal overhead.
     *
     * Time: O(N) | Space: O(min(N, K))
     */
    fun optimal(nums: IntArray, k: Int): Long {
        if (nums.size < 2) return 0L
        var pairs = 0L
        if (k <= 100_000) {
            val seen = LongArray(k)
            for (x in nums) {
                val rem = ((x % k) + k) % k
                val comp = if (rem == 0) 0 else k - rem
                pairs += seen[comp]
                seen[rem]++
            }
        } else {
            val seen = HashMap<Int, Long>()
            for (x in nums) {
                val rem = ((x % k) + k) % k
                val comp = if (rem == 0) 0 else k - rem
                pairs += seen.getOrDefault(comp, 0L)
                seen[rem] = seen.getOrDefault(rem, 0L) + 1L
            }
        }
        return pairs
    }
}
