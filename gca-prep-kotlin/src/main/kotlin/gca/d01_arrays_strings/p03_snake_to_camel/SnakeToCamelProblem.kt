package gca.d01_arrays_strings.p03_snake_to_camel

/**
 * Domain 1 — Arrays & Strings | P03: Snake Case to Lower Camel Case [Q1/Q2 — Easy/Med]
 *
 * Problem:
 * Given a string `text` containing space-separated tokens, convert each token from
 * snake_case to lowerCamelCase while preserving any leading or trailing underscores
 * on that token.
 *
 * Rules:
 * - Words are separated by single spaces `' '`. Preserve spacing exactly.
 * - Any leading `'_'` and trailing `'_'` characters on a token stay untouched.
 * - Internal `'_'` characters between word parts inside a token are removed, and the
 *   first character of each subsequent word part is uppercased.
 * - Tokens consisting solely of underscores are returned unchanged.
 *
 * Examples:
 * - `"hello_world"` -> `"helloWorld"`
 * - `"__hello_world_ test_case"` -> `"__helloWorld_ testCase"`
 * - `"___ _a_b_c_"` -> `"___ _aBC_"`
 *
 * Target Complexity:
 * - Time: O(N)
 * - Space: O(N)
 */
object SnakeToCamelProblem {
    fun solve(text: String): String {
        TODO("Implement your solution without AI assistance")
    }
}

fun main() {
    val sample = "__hello_world_ test_case"
    println(SnakeToCamelProblem.solve(sample))
}
