package gca.d04_sliding_window_intervals.p02_merge_time_windows

/**
 * Domain 4 — P02 Reference Solutions: Merge Time Windows
 */
object MergeTimeWindowsSolution {

    /**
     * Practical approach: copy and sort intervals by start ascending, then sweep linearly
     * maintaining the active merged interval `[curStart, curEnd]`.
     *
     * Time: O(N log N) | Space: O(N)
     */
    fun practical(intervals: Array<IntArray>): Array<IntArray> {
        if (intervals.isEmpty()) return emptyArray()
        val sorted = intervals.map { intArrayOf(it[0], it[1]) }
            .sortedWith(compareBy<IntArray> { it[0] }.thenBy { it[1] })

        val merged = ArrayList<IntArray>()
        var cur = sorted[0]
        for (i in 1 until sorted.size) {
            val next = sorted[i]
            if (next[0] <= cur[1]) {
                cur[1] = maxOf(cur[1], next[1])
            } else {
                merged.add(cur)
                cur = next
            }
        }
        merged.add(cur)
        return merged.toTypedArray()
    }

    /**
     * Idiomatic Kotlin approach: `sortedBy { it[0] }` paired with `fold` into a `MutableList`
     * of `Pair<Int, Int>` before converting to `Array<IntArray>`.
     *
     * Time: O(N log N) | Space: O(N)
     */
    fun idiomatic(intervals: Array<IntArray>): Array<IntArray> {
        if (intervals.isEmpty()) return emptyArray()
        return intervals
            .sortedWith(compareBy({ it[0] }, { it[1] }))
            .fold(mutableListOf<IntArray>()) { acc, iv ->
                val last = acc.lastOrNull()
                if (last == null || iv[0] > last[1]) {
                    acc.add(intArrayOf(iv[0], iv[1]))
                } else {
                    last[1] = maxOf(last[1], iv[1])
                }
                acc
            }
            .toTypedArray()
    }

    /**
     * Optimal approach: sort a primitive index permutation (or shallow copy) and compact
     * merged ranges directly without boxing `Pair` objects or creating redundant copies.
     *
     * Time: O(N log N) | Space: O(N)
     */
    fun optimal(intervals: Array<IntArray>): Array<IntArray> {
        val n = intervals.size
        if (n == 0) return emptyArray()
        if (n == 1) return arrayOf(intArrayOf(intervals[0][0], intervals[0][1]))

        val sorted = intervals.copyOf()
        sorted.sortWith(compareBy<IntArray> { it[0] }.thenBy { it[1] })

        val out = ArrayList<IntArray>(n)
        var curStart = sorted[0][0]
        var curEnd = sorted[0][1]

        for (i in 1 until n) {
            val s = sorted[i][0]
            val e = sorted[i][1]
            if (s <= curEnd) {
                if (e > curEnd) curEnd = e
            } else {
                out.add(intArrayOf(curStart, curEnd))
                curStart = s
                curEnd = e
            }
        }
        out.add(intArrayOf(curStart, curEnd))
        return out.toTypedArray()
    }
}
