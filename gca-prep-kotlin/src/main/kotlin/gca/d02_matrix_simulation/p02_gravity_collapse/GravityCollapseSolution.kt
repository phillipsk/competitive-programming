package gca.d02_matrix_simulation.p02_gravity_collapse

/**
 * Domain 2 — P02 Reference Solutions: Gravity Collapse
 */
object GravityCollapseSolution {

    /**
     * Practical approach: copy the grid, then repeatedly drop any `'#'` whose cell
     * directly below is `'.'` until no block moves in a full pass. Intuitive, though
     * worst-case O(M^2 * N) if blocks fall through tall empty columns.
     *
     * Time: O(M^2 * N) | Space: O(M * N)
     */
    fun practical(grid: Array<CharArray>): Array<CharArray> {
        if (grid.isEmpty() || grid[0].isEmpty()) return emptyArray()
        val rows = grid.size
        val cols = grid[0].size
        val out = Array(rows) { r -> grid[r].copyOf() }

        var moved = true
        while (moved) {
            moved = false
            for (r in rows - 2 downTo 0) {
                for (c in 0 until cols) {
                    if (out[r][c] == '#' && out[r + 1][c] == '.') {
                        out[r + 1][c] = '#'
                        out[r][c] = '.'
                        moved = true
                    }
                }
            }
        }
        return out
    }

    /**
     * Idiomatic Kotlin approach: process each column segment between `'*'` obstacles,
     * counting `'#'` blocks per segment and placing them at the bottom of the segment.
     *
     * Time: O(M * N) | Space: O(M * N)
     */
    fun idiomatic(grid: Array<CharArray>): Array<CharArray> {
        if (grid.isEmpty() || grid[0].isEmpty()) return emptyArray()
        val rows = grid.size
        val cols = grid[0].size
        val out = Array(rows) { CharArray(cols) { '.' } }

        for (c in 0 until cols) {
            var count = 0
            for (r in 0 until rows) {
                when (grid[r][c]) {
                    '#' -> count++
                    '*' -> {
                        out[r][c] = '*'
                        repeat(count) { k -> out[r - 1 - k][c] = '#' }
                        count = 0
                    }
                }
            }
            repeat(count) { k -> out[rows - 1 - k][c] = '#' }
        }
        return out
    }

    /**
     * Optimal approach: bottom-up two-pointer (`writeRow`) compaction per column.
     * Writes directly into a fresh output matrix in a single pass per column with
     * zero extra allocations or repeated grid scans.
     *
     * Time: O(M * N) | Space: O(M * N) output only
     */
    fun optimal(grid: Array<CharArray>): Array<CharArray> {
        if (grid.isEmpty() || grid[0].isEmpty()) return emptyArray()
        val rows = grid.size
        val cols = grid[0].size
        val out = Array(rows) { CharArray(cols) { '.' } }

        for (c in 0 until cols) {
            var writeRow = rows - 1
            for (r in rows - 1 downTo 0) {
                when (grid[r][c]) {
                    '*' -> {
                        out[r][c] = '*'
                        writeRow = r - 1
                    }
                    '#' -> {
                        out[writeRow][c] = '#'
                        writeRow--
                    }
                }
            }
        }
        return out
    }
}
