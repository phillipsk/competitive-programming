package gca.d01_arrays_strings.p03_snake_to_camel

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class SnakeToCamelProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals("helloWorld", SnakeToCamelProblem.solve("hello_world"))
        assertEquals("__helloWorld_ testCase", SnakeToCamelProblem.solve("__hello_world_ test_case"))
        assertEquals("___ _aBC_", SnakeToCamelProblem.solve("___ _a_b_c_"))
        assertEquals("", SnakeToCamelProblem.solve(""))
        assertEquals("single", SnakeToCamelProblem.solve("single"))
    }
}
