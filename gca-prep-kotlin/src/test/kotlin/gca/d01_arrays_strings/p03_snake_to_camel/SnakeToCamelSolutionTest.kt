package gca.d01_arrays_strings.p03_snake_to_camel

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class SnakeToCamelSolutionTest {
    @Test
    fun `all permutations match across normal and edge cases`() {
        val cases = listOf(
            "" to "",
            "single" to "single",
            "hello_world" to "helloWorld",
            "__hello_world_ test_case" to "__helloWorld_ testCase",
            "___ _a_b_c_" to "___ _aBC_",
            "  leading_space  trailing_ " to "  leadingSpace  trailing_ ",
            "already_done_multi_part_var" to "alreadyDoneMultiPartVar"
        )
        for ((input, expected) in cases) {
            assertEquals(expected, SnakeToCamelSolution.practical(input))
            assertEquals(expected, SnakeToCamelSolution.idiomatic(input))
            assertEquals(expected, SnakeToCamelSolution.optimal(input))
        }
    }
}
