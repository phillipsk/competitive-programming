package gca.d05_binary_search_bfs.p01_ribbon_cutting

/**
 * Domain 5 — P01 Reference Solutions: Cutting Ribbons
 */
object RibbonCuttingSolution {

    /**
     * Practical approach: linear scan downward from `max(ribbons)` down to `1`, returning
     * the first length `L` that yields at least `k` pieces. Useful to verify small cases,
     * though too slow when `max(ribbons)` is large.
     *
     * Time: O(N * max(ribbons)) | Space: O(1)
     */
    fun practical(ribbons: IntArray, k: Long): Int {
        if (k <= 0L || ribbons.isEmpty()) return 0
        val maxLen = ribbons.maxOrNull() ?: return 0
        for (len in maxLen downTo 1) {
            var count = 0L
            for (r in ribbons) {
                count += r / len
            }
            if (count >= k) return len
        }
        return 0
    }

    /**
     * Idiomatic Kotlin approach: binary search over `[1..maxLen]` using `sumOf` to count
     * total cut segments at each candidate length.
     *
     * Time: O(N log(maxLen)) | Space: O(1)
     */
    fun idiomatic(ribbons: IntArray, k: Long): Int {
        if (k <= 0L || ribbons.isEmpty()) return 0
        var lo = 1
        var hi = ribbons.max()
        var best = 0
        while (lo <= hi) {
            val mid = lo + (hi - lo) / 2
            val pieces = ribbons.sumOf { (it / mid).toLong() }
            if (pieces >= k) {
                best = mid
                lo = mid + 1
            } else {
                hi = mid - 1
            }
        }
        return best
    }

    /**
     * Optimal approach: binary search on `[1..maxLen]` with two optimizations:
     * (1) pre-check total sum vs `k` so impossible queries exit immediately in O(N), and
     * (2) break out of the inner count loop as soon as `pieces >= k`.
     *
     * Time: O(N log(maxLen)) | Space: O(1)
     */
    fun optimal(ribbons: IntArray, k: Long): Int {
        if (k <= 0L || ribbons.isEmpty()) return 0
        var total = 0L
        var maxLen = 0
        for (r in ribbons) {
            if (r > 0) {
                total += r
                if (r > maxLen) maxLen = r
            }
        }
        if (total < k || maxLen == 0) return 0

        var lo = 1
        var hi = maxLen
        var best = 0
        while (lo <= hi) {
            val mid = lo + (hi - lo) / 2
            var pieces = 0L
            for (r in ribbons) {
                pieces += r / mid
                if (pieces >= k) break
            }
            if (pieces >= k) {
                best = mid
                lo = mid + 1
            } else {
                hi = mid - 1
            }
        }
        return best
    }
}
