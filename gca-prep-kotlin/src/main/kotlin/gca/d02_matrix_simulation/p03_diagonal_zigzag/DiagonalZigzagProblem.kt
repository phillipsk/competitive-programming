package gca.d02_matrix_simulation.p03_diagonal_zigzag

/**
 * Domain 2 — 2D Matrix & Simulation | P03: Diagonal Zigzag Traverse [Q3 — Medium]
 *
 * Problem:
 * Given an `m x n` integer `matrix`, return an `IntArray` containing all elements
 * visited along anti-diagonals (`r + c == d` for `d = 0..(m + n - 2)`) in alternating
 * zigzag order:
 * - For even `d`: traverse **up-right** (`r` decreasing, `c` increasing).
 * - For odd `d`: traverse **down-left** (`r` increasing, `c` decreasing).
 *
 * Example:
 * ```
 * matrix = [
 *   [1, 2, 3],
 *   [4, 5, 6],
 *   [7, 8, 9]
 * ]
 * ```
 * Output: `[1, 2, 4, 7, 5, 3, 6, 8, 9]`
 *
 * Target Complexity:
 * - Time: O(M * N)
 * - Space: O(1) extra (excluding output `IntArray`)
 */
object DiagonalZigzagProblem {
    fun solve(matrix: Array<IntArray>): IntArray {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6),
        intArrayOf(7, 8, 9)
    )
    println(DiagonalZigzagProblem.solve(sample).contentToString())
}
