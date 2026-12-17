package gca.d05_binary_search_bfs.p03_kth_largest_stream

import java.util.PriorityQueue

/**
 * Domain 5 — P03 Reference Solutions: K-th Largest in Stream
 */
object KthLargestStreamSolution {

    /**
     * Practical approach: maintain a sorted growing `ArrayList<Int>` (binary-searching
     * insertion position) and read index `list.size - k`. Simple to trace, though insertion
     * shifting makes it O(N^2).
     *
     * Time: O(N^2) | Space: O(N)
     */
    fun practical(k: Int, nums: IntArray): IntArray {
        if (k <= 0) return IntArray(nums.size) { Int.MIN_VALUE }
        val sorted = ArrayList<Int>(nums.size)
        val out = IntArray(nums.size)

        for (i in nums.indices) {
            val v = nums[i]
            val pos = sorted.binarySearch(v).let { if (it >= 0) it else -it - 1 }
            sorted.add(pos, v)
            out[i] = if (sorted.size < k) Int.MIN_VALUE else sorted[sorted.size - k]
        }
        return out
    }

    /**
     * Idiomatic Kotlin approach: `PriorityQueue<Int>` min-heap of size at most `k` mapped
     * over `nums.indices` with `IntArray(nums.size) { ... }`.
     *
     * Time: O(N log K) | Space: O(K)
     */
    fun idiomatic(k: Int, nums: IntArray): IntArray {
        if (k <= 0) return IntArray(nums.size) { Int.MIN_VALUE }
        val minHeap = PriorityQueue<Int>(k + 1)
        return IntArray(nums.size) { i ->
            minHeap.offer(nums[i])
            if (minHeap.size > k) minHeap.poll()
            if (minHeap.size < k) Int.MIN_VALUE else minHeap.peek()
        }
    }

    /**
     * Optimal approach: bounded min-heap (`PriorityQueue`) that skips heap updates whenever
     * the heap already holds `k` elements and the incoming value is `<= minHeap.peek()`.
     * Preserves O(N log K) worst-case while minimizing heap churn on descending/low inputs.
     *
     * Time: O(N log K) | Space: O(K)
     */
    fun optimal(k: Int, nums: IntArray): IntArray {
        if (k <= 0) return IntArray(nums.size) { Int.MIN_VALUE }
        val out = IntArray(nums.size)
        val minHeap = PriorityQueue<Int>(k)

        for (i in nums.indices) {
            val x = nums[i]
            if (minHeap.size < k) {
                minHeap.offer(x)
            } else if (x > minHeap.peek()) {
                minHeap.poll()
                minHeap.offer(x)
            }
            out[i] = if (minHeap.size < k) Int.MIN_VALUE else minHeap.peek()
        }
        return out
    }
}
