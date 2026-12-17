package gca.d01_arrays_strings.p01_neighbor_peaks

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

@Tag("practice")
class NeighborPeaksProblemTest {
    @Test
    fun `examples and edge cases`() {
        assertEquals(2, NeighborPeaksProblem.solve(intArrayOf(1, 3, 2, 4, 1)))
        assertEquals(1, NeighborPeaksProblem.solve(intArrayOf(5)))
        assertEquals(0, NeighborPeaksProblem.solve(intArrayOf()))
        assertEquals(0, NeighborPeaksProblem.solve(intArrayOf(2, 2, 2)))
        assertEquals(1, NeighborPeaksProblem.solve(intArrayOf(10, 5, 1)))
        assertEquals(1, NeighborPeaksProblem.solve(intArrayOf(1, 5, 10)))
    }
}
