package gca.d05_binary_search_bfs.p02_grid_spread_bfs

/**
 * Domain 5 — P02 Reference Solutions: Multi-Source Grid Spread
 */
object GridSpreadBfsSolution {

    /**
     * Practical approach: simulate minute-by-minute grid waves by scanning the board each
     * minute and activating neighbors of `2`s in a next-wave copy. Simple to verify on
     * small boards, though quadratic `O((M*N)^2)` on long snake paths.
     *
     * Time: O((M * N)^2) | Space: O(M * N)
     */
    fun practical(grid: Array<IntArray>): Int {
        if (grid.isEmpty() || grid[0].isEmpty()) return 0
        val rows = grid.size
        val cols = grid[0].size
        var board = Array(rows) { r -> grid[r].copyOf() }

        var remaining = 0
        for (r in 0 until rows) {
            for (c in 0 until cols) {
                if (board[r][c] == 1) remaining++
            }
        }
        if (remaining == 0) return 0

        val dr = intArrayOf(0, 1, 0, -1)
        val dc = intArrayOf(1, 0, -1, 0)
        var minutes = 0

        while (remaining > 0) {
            val next = Array(rows) { r -> board[r].copyOf() }
            var changed = false
            for (r in 0 until rows) {
                for (c in 0 until cols) {
                    if (board[r][c] == 2) {
                        for (d in 0 until 4) {
                            val nr = r + dr[d]
                            val nc = c + dc[d]
                            if (nr in 0 until rows && nc in 0 until cols && next[nr][nc] == 1) {
                                next[nr][nc] = 2
                                remaining--
                                changed = true
                            }
                        }
                    }
                }
            }
            if (!changed) return -1
            board = next
            minutes++
        }
        return minutes
    }

    /**
     * Idiomatic Kotlin approach: multi-source BFS using Kotlin's stdlib `ArrayDeque<Pair<Int, Int>>`
     * with level-by-level `repeat(queue.size)` expansion.
     *
     * Time: O(M * N) | Space: O(M * N)
     */
    fun idiomatic(grid: Array<IntArray>): Int {
        if (grid.isEmpty() || grid[0].isEmpty()) return 0
        val rows = grid.size
        val cols = grid[0].size
        val board = Array(rows) { r -> grid[r].copyOf() }
        val queue = ArrayDeque<Pair<Int, Int>>()
        var remaining = 0

        for (r in 0 until rows) {
            for (c in 0 until cols) {
                when (board[r][c]) {
                    2 -> queue.addLast(r to c)
                    1 -> remaining++
                }
            }
        }
        if (remaining == 0) return 0

        val dirs = listOf(0 to 1, 1 to 0, 0 to -1, -1 to 0)
        var minutes = 0

        while (queue.isNotEmpty() && remaining > 0) {
            minutes++
            repeat(queue.size) {
                val (r, c) = queue.removeFirst()
                for ((dr, dc) in dirs) {
                    val nr = r + dr
                    val nc = c + dc
                    if (nr in 0 until rows && nc in 0 until cols && board[nr][nc] == 1) {
                        board[nr][nc] = 2
                        remaining--
                        queue.addLast(nr to nc)
                    }
                }
            }
        }
        return if (remaining == 0) minutes else -1
    }

    /**
     * Optimal approach: multi-source BFS encoding cell coordinates `(r * cols + c)` as
     * primitive `Int` values inside a flat `IntArray` ring/linear queue. Zero `Pair` boxing
     * or list allocations during traversal.
     *
     * Time: O(M * N) | Space: O(M * N)
     */
    fun optimal(grid: Array<IntArray>): Int {
        if (grid.isEmpty() || grid[0].isEmpty()) return 0
        val rows = grid.size
        val cols = grid[0].size
        val total = rows * cols
        val state = IntArray(total)
        val queue = IntArray(total)
        var head = 0
        var tail = 0
        var remaining = 0

        for (r in 0 until rows) {
            val rowArr = grid[r]
            val base = r * cols
            for (c in 0 until cols) {
                val v = rowArr[c]
                val idx = base + c
                state[idx] = v
                if (v == 2) {
                    queue[tail++] = idx
                } else if (v == 1) {
                    remaining++
                }
            }
        }
        if (remaining == 0) return 0

        val dr = intArrayOf(0, 1, 0, -1)
        val dc = intArrayOf(1, 0, -1, 0)
        var minutes = 0

        while (head < tail && remaining > 0) {
            val levelEnd = tail
            minutes++
            while (head < levelEnd) {
                val idx = queue[head++]
                val r = idx / cols
                val c = idx % cols
                for (d in 0 until 4) {
                    val nr = r + dr[d]
                    val nc = c + dc[d]
                    if (nr in 0 until rows && nc in 0 until cols) {
                        val nIdx = nr * cols + nc
                        if (state[nIdx] == 1) {
                            state[nIdx] = 2
                            remaining--
                            queue[tail++] = nIdx
                        }
                    }
                }
            }
        }
        return if (remaining == 0) minutes else -1
    }
}
