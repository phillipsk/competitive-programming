package gca.d02_matrix_simulation.p03_diagonal_zigzag

/**
 * Domain 2 — P03 Reference Solutions: Diagonal Zigzag Traverse
 */
object DiagonalZigzagSolution {

    /**
     * Practical approach: group elements into buckets keyed by anti-diagonal sum
     * `d = r + c`, then reverse even-indexed diagonals before concatenating.
     * Very hard to mess up indexing under time pressure, at the cost of O(M*N) buckets.
     *
     * Time: O(M * N) | Space: O(M * N)
     */
    fun practical(matrix: Array<IntArray>): IntArray {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return IntArray(0)
        val rows = matrix.size
        val cols = matrix[0].size
        val buckets = Array(rows + cols - 1) { ArrayList<Int>() }

        for (r in 0 until rows) {
            for (c in 0 until cols) {
                buckets[r + c].add(matrix[r][c])
            }
        }

        val out = IntArray(rows * cols)
        var idx = 0
        for (d in buckets.indices) {
            val list = buckets[d]
            if (d % 2 == 0) list.reverse()
            for (v in list) out[idx++] = v
        }
        return out
    }

    /**
     * Idiomatic Kotlin approach: iterate each diagonal index `d` directly and compute
     * the exact valid row range `[minR..maxR]`, reversing iteration order by parity of `d`.
     *
     * Time: O(M * N) | Space: O(1) extra
     */
    fun idiomatic(matrix: Array<IntArray>): IntArray {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return IntArray(0)
        val rows = matrix.size
        val cols = matrix[0].size
        val out = IntArray(rows * cols)
        var idx = 0

        for (d in 0 until (rows + cols - 1)) {
            val minR = maxOf(0, d - (cols - 1))
            val maxR = minOf(rows - 1, d)
            val rowSeq = if (d % 2 == 0) (maxR downTo minR) else (minR..maxR)
            for (r in rowSeq) {
                out[idx++] = matrix[r][d - r]
            }
        }
        return out
    }

    /**
     * Optimal approach: direct state-machine walk `(r, c, upRight)` bouncing cleanly
     * at the four matrix edges (checking `c == cols - 1` before `r == 0`, and
     * `r == rows - 1` before `c == 0` to avoid corner out-of-bounds bugs).
     *
     * Time: O(M * N) | Space: O(1) extra
     */
    fun optimal(matrix: Array<IntArray>): IntArray {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return IntArray(0)
        val rows = matrix.size
        val cols = matrix[0].size
        val total = rows * cols
        val out = IntArray(total)

        var r = 0
        var c = 0
        var upRight = true

        for (i in 0 until total) {
            out[i] = matrix[r][c]
            if (upRight) {
                when {
                    c == cols - 1 -> { r++; upRight = false }
                    r == 0 -> { c++; upRight = false }
                    else -> { r--; c++ }
                }
            } else {
                when {
                    r == rows - 1 -> { c++; upRight = true }
                    c == 0 -> { r++; upRight = true }
                    else -> { r++; c-- }
                }
            }
        }
        return out
    }
}
