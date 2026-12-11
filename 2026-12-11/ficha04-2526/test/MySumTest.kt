import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class MySumTest {
    @Test
    fun mySum() {
        assertEquals(10,listOf(1, 2, 3, 4).mySum())
        assertEquals(10,listOf(-5, 5, 10).mySum())
        assertEquals(7,listOf(7).mySum())
        assertEquals(-7,listOf(-3, -4).mySum())
        assertEquals(0,emptyList<Int>().mySum())
    }

}