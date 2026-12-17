package gca.d02_matrix_simulation.p01_spiral_boundary

/**
 * Domain 2 — 2D Matrix & Simulation | P01: Spiral Boundary Traversal [Q3 — Medium]
 *
 * Problem:
 * Given an `m x n` 2D integer `matrix`, return a `List<Int>` containing all elements
 * in clockwise spiral order starting from the top-left corner `(0, 0)`.
 *
 * Rules:
 * - Handle empty matrices (`0` rows or `0` columns) by returning `emptyList()`.
 * - Handle rectangular (`m != n`), `1 x n`, and `m x 1` matrices cleanly without
 *   visiting any cell twice.
 *
 * Example:
 * ```
 * matrix = [
 *   [1, 2, 3],
 *   [4, 5, 6],
 *   [7, 8, 9]
 * ]
 * ```
 * Output: `[1, 2, 3, 6, 9, 8, 7, 4, 5]`
 *
 * Target Complexity:
 * - Time: O(M * N)
 * - Space: O(1) extra (excluding the output list)
 */
object SpiralBoundaryProblem {
    fun solve(matrix: Array<IntArray>): List<Int> {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6),
        intArrayOf(7, 8, 9)
    )
    println(SpiralBoundaryProblem.solve(sample))
}
