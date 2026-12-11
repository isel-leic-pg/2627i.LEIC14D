import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class ValidCardTest {
    @Test
    fun validCard_isOK() {
        assertTrue(validCard(Card('A',Suit.H)))
        assertFalse(validCard(Card('X',Suit.S)))
    }

    @Test
    fun toText_isOK() {
        val my_card = Card('A', Suit.H)

        assertEquals("A♥", my_card.toText())
        assertEquals("??", Card('X',Suit.S).toText())
    }
}