package gca.d03_hashmaps_pairs.p02_digit_anagram_pairs

/**
 * Domain 3 — P02 Reference Solutions: Digit Anagram Pairs
 */
object DigitAnagramPairsSolution {

    /**
     * Practical approach: convert each integer to a sorted character string and count
     * frequencies in a `HashMap<String, Long>`. Clean and unmistakable, though allocates
     * one string + char array per number.
     *
     * Time: O(N * D log D) | Space: O(N * D)
     */
    fun practical(nums: IntArray): Long {
        val freq = HashMap<String, Long>()
        var pairs = 0L
        for (x in nums) {
            val chars = x.toString().toCharArray()
            chars.sort()
            val key = String(chars)
            val prev = freq.getOrDefault(key, 0L)
            pairs += prev
            freq[key] = prev + 1L
        }
        return pairs
    }

    /**
     * Idiomatic Kotlin approach: group numbers by sorted digit signature and sum `c * (c - 1) / 2`
     * across all signature buckets.
     *
     * Time: O(N * D log D) | Space: O(N * D)
     */
    fun idiomatic(nums: IntArray): Long =
        nums.asSequence()
            .groupingBy { it.toString().toCharArray().sorted().joinToString("") }
            .eachCount()
            .values
            .sumOf { count ->
                val c = count.toLong()
                c * (c - 1L) / 2L
            }

    /**
     * Optimal approach: pack the 10-digit histogram into a single 64-bit `Long` signature
     * (4 bits per digit `0..9`; since an `Int` has at most 10 digits, no nibble can exceed 10
     * or overflow 4 bits). Eliminates all string and array allocations.
     *
     * Time: O(N * D) | Space: O(N)
     */
    fun optimal(nums: IntArray): Long {
        if (nums.size < 2) return 0L
        val freq = HashMap<Long, Long>(nums.size)
        var pairs = 0L
        for (x in nums) {
            val sig = digitSignature(x)
            val prev = freq.getOrDefault(sig, 0L)
            pairs += prev
            freq[sig] = prev + 1L
        }
        return pairs
    }

    private fun digitSignature(value: Int): Long {
        if (value == 0) return 1L
        var v = value
        var sig = 0L
        while (v > 0) {
            val d = v % 10
            sig += 1L shl (d * 4)
            v /= 10
        }
        return sig
    }
}
