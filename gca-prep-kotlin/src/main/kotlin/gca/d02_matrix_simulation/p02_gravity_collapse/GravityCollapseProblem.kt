package gca.d02_matrix_simulation.p02_gravity_collapse

/**
 * Domain 2 — 2D Matrix & Simulation | P02: Gravity Collapse [Q3 — Medium]
 *
 * Problem:
 * Given an `m x n` grid of characters containing:
 * - `'.'` — empty cell
 * - `'#'` — movable block
 * - `'*'` — fixed obstacle
 *
 * Simulate gravity pulling every movable `'#'` block straight down within its column
 * until it hits the bottom row, a fixed `'*'` obstacle, or another resting `'#'` block.
 * Return a **new** `Array<CharArray>` representing the settled grid (do not mutate input).
 *
 * Example:
 * ```
 * Input:
 *   # . *
 *   . # .
 *   * . #
 *   . . .
 *
 * Output:
 *   . . *
 *   # . .
 *   * . .
 *   . # #
 * ```
 * (Column 0's top `#` stops above the obstacle `*` at row 2; columns 1 & 2 drop to row 3.)
 *
 * Target Complexity:
 * - Time: O(M * N)
 * - Space: O(M * N) for the returned grid (O(1) extra work)
 */
object GravityCollapseProblem {
    fun solve(grid: Array<CharArray>): Array<CharArray> {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = arrayOf(
        charArrayOf('#', '.', '*'),
        charArrayOf('.', '#', '.'),
        charArrayOf('*', '.', '#'),
        charArrayOf('.', '.', '.')
    )
    GravityCollapseProblem.solve(sample).forEach { println(it.concatToString()) }
}
