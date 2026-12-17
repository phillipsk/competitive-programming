package gca.d05_binary_search_bfs.p02_grid_spread_bfs

/**
 * Domain 5 — Binary Search, Grid BFS & Heaps | P02: Multi-Source Grid Spread [Q4 — Medium]
 *
 * Problem:
 * Given an `m x n` integer grid where:
 * - `0` represents an empty barrier cell
 * - `1` represents an unreached target cell
 * - `2` represents an active source cell
 *
 * Every minute, every active `2` cell activates all orthogonally adjacent (up, down,
 * left, right) `1` cells simultaneously. Return the minimum number of minutes required
 * so that no `1` cells remain, or `-1` if at least one `1` cell can never be reached.
 * Do not mutate the input `grid`.
 *
 * Examples:
 * - `[[2,1,1],[1,1,0],[0,1,1]]` -> `4`
 * - `[[2,1,1],[0,1,1],[1,0,1]]` -> `-1` (bottom-left `1` is isolated)
 * - `[[0,2]]` -> `0` (no `1` cells to activate)
 *
 * Target Complexity:
 * - Time: O(M * N)
 * - Space: O(M * N)
 */
object GridSpreadBfsProblem {
    fun solve(grid: Array<IntArray>): Int {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = arrayOf(
        intArrayOf(2, 1, 1),
        intArrayOf(1, 1, 0),
        intArrayOf(0, 1, 1)
    )
    println("Minutes to full spread = ${GridSpreadBfsProblem.solve(sample)}")
}
