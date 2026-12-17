package gca.d04_sliding_window_intervals.p01_longest_unique_window

/**
 * Domain 4 — P01 Reference Solutions: Longest Unique Substring
 */
object LongestUniqueWindowSolution {

    /**
     * Practical approach: expand a sliding window `[left..right]` using a `HashSet<Char>`,
     * shrinking from `left` while the incoming character is already in the set.
     * Easy to write from scratch with zero off-by-one confusion.
     *
     * Time: O(N) | Space: O(min(N, Alphabet))
     */
    fun practical(s: String): Int {
        val window = HashSet<Char>()
        var left = 0
        var best = 0
        for (right in s.indices) {
            val ch = s[right]
            while (!window.add(ch)) {
                window.remove(s[left])
                left++
            }
            best = maxOf(best, right - left + 1)
        }
        return best
    }

    /**
     * Idiomatic Kotlin approach: `foldIndexed` tracking `(left, best)` alongside a
     * `HashMap<Char, Int>` of last-seen indices so `left` jumps directly past duplicates.
     *
     * Time: O(N) | Space: O(min(N, Alphabet))
     */
    fun idiomatic(s: String): Int {
        val lastSeen = HashMap<Char, Int>()
        var left = 0
        return s.foldIndexed(0) { right, best, ch ->
            lastSeen[ch]?.let { prev ->
                if (prev >= left) left = prev + 1
            }
            lastSeen[ch] = right
            maxOf(best, right - left + 1)
        }
    }

    /**
     * Optimal approach: single-pass index-jump window using an unboxed `IntArray(128)` for
     * ASCII characters (with a `HashMap` fallback only if a non-ASCII character appears).
     * Avoids boxing `Char` and `Int` on the common ASCII path and never shrinks `left` step-by-step.
     *
     * Time: O(N) | Space: O(1) for ASCII
     */
    fun optimal(s: String): Int {
        if (s.isEmpty()) return 0
        val asciiLast = IntArray(128) { -1 }
        var extraLast: HashMap<Char, Int>? = null
        var left = 0
        var best = 0

        for (right in s.indices) {
            val ch = s[right]
            val code = ch.code
            val prev = if (code < 128) {
                asciiLast[code].also { asciiLast[code] = right }
            } else {
                val map = extraLast ?: HashMap<Char, Int>().also { extraLast = it }
                (map.put(ch, right) ?: -1)
            }
            if (prev >= left) {
                left = prev + 1
            }
            val len = right - left + 1
            if (len > best) best = len
        }
        return best
    }
}
