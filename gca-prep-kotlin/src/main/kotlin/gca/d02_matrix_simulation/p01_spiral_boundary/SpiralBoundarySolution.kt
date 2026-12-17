package gca.d02_matrix_simulation.p01_spiral_boundary

/**
 * Domain 2 — P01 Reference Solutions: Spiral Boundary Traversal
 */
object SpiralBoundarySolution {

    /**
     * Practical approach: simulation with a `visited` boolean grid and 4 clockwise
     * direction vectors `(dr, dc)`. Turns clockwise whenever the next cell is out of
     * bounds or already visited.
     *
     * Time: O(M * N) | Space: O(M * N) for the visited matrix
     */
    fun practical(matrix: Array<IntArray>): List<Int> {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return emptyList()
        val rows = matrix.size
        val cols = matrix[0].size
        val total = rows * cols
        val visited = Array(rows) { BooleanArray(cols) }
        val result = ArrayList<Int>(total)

        val dr = intArrayOf(0, 1, 0, -1)
        val dc = intArrayOf(1, 0, -1, 0)
        var r = 0
        var c = 0
        var dir = 0

        repeat(total) {
            result.add(matrix[r][c])
            visited[r][c] = true
            val nr = r + dr[dir]
            val nc = c + dc[dir]
            if (nr in 0 until rows && nc in 0 until cols && !visited[nr][nc]) {
                r = nr
                c = nc
            } else {
                dir = (dir + 1) % 4
                r += dr[dir]
                c += dc[dir]
            }
        }
        return result
    }

    /**
     * Idiomatic Kotlin approach: recursive layer peeling using `buildList`.
     * Reads each outer ring cleanly from `(top..bottom, left..right)` and recurses
     * inward. Clean to trace, though allocates small stack frames per ring.
     *
     * Time: O(M * N) | Space: O(min(M, N)) recursion stack
     */
    fun idiomatic(matrix: Array<IntArray>): List<Int> {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return emptyList()
        return buildList(matrix.size * matrix[0].size) {
            fun peel(top: Int, bottom: Int, left: Int, right: Int) {
                if (top > bottom || left > right) return
                for (c in left..right) add(matrix[top][c])
                for (r in (top + 1)..bottom) add(matrix[r][right])
                if (top < bottom) {
                    for (c in (right - 1) downTo left) add(matrix[bottom][c])
                }
                if (left < right) {
                    for (r in (bottom - 1) downTo (top + 1)) add(matrix[r][left])
                }
                peel(top + 1, bottom - 1, left + 1, right - 1)
            }
            peel(0, matrix.lastIndex, 0, matrix[0].lastIndex)
        }
    }

    /**
     * Optimal approach: iterative 4-boundary shrinking (`top`, `bottom`, `left`, `right`).
     * Achieves strict O(1) auxiliary space with zero recursion or visited-matrix overhead,
     * guarding the bottom and left sweeps when `top <= bottom` and `left <= right`.
     *
     * Time: O(M * N) | Space: O(1) extra
     */
    fun optimal(matrix: Array<IntArray>): List<Int> {
        if (matrix.isEmpty() || matrix[0].isEmpty()) return emptyList()
        val rows = matrix.size
        val cols = matrix[0].size
        val result = ArrayList<Int>(rows * cols)

        var top = 0
        var bottom = rows - 1
        var left = 0
        var right = cols - 1

        while (top <= bottom && left <= right) {
            for (c in left..right) result.add(matrix[top][c])
            top++

            for (r in top..bottom) result.add(matrix[r][right])
            right--

            if (top <= bottom) {
                for (c in right downTo left) result.add(matrix[bottom][c])
                bottom--
            }
            if (left <= right) {
                for (r in bottom downTo top) result.add(matrix[r][left])
                left++
            }
        }
        return result
    }
}
