package gca.d03_hashmaps_pairs.p01_modulo_pairs

/**
 * Domain 3 — HashMaps & Pairs | P01: Modulo Complement Pairs [Q4 — Medium]
 *
 * Problem:
 * Given an integer array `nums` (which may contain negative, zero, or positive values)
 * and a positive integer `k` (`k >= 1`), return the number of index pairs `(i, j)` with
 * `0 <= i < j < nums.size` such that `(nums[i] + nums[j]) % k == 0`.
 *
 * Rules:
 * - Return the count as a `Long` (pair counts can exceed `Int.MAX_VALUE`).
 * - Watch out for negative numbers (e.g. `(-3 + 8) % 5 == 0`) and `Int` addition overflow.
 *
 * Examples:
 * - `nums = [30, 20, 150, 100, 40], k = 60` -> `3L` (`(30,150), (20,100), (20,40)`)
 * - `nums = [60, 60, 60], k = 60` -> `3L`
 * - `nums = [-3, 8, 2, -7], k = 5` -> `4L` (`(-3, 8), (-3, -7), (8, 2), (2, -7)`)
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(min(N, K))
 */
object ModuloPairsProblem {
    fun solve(nums: IntArray, k: Int): Long {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = intArrayOf(30, 20, 150, 100, 40)
    println("Modulo pairs = ${ModuloPairsProblem.solve(sample, 60)}")
}
