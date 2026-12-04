import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class funcsTest {
    @Test
    fun isAlpha_isOk_when_true() {
        assertTrue(isAlpha('k'))
        assertTrue(isAlpha('K'))
        assertTrue(isAlpha('a'))
        assertTrue(isAlpha('z'))
        assertTrue(isAlpha('A'))
        assertTrue(isAlpha('Z'))
    }

    @Test
    fun isAlpha_isOk_when_false() {
        assertFalse(isAlpha('_'))
        assertFalse(isAlpha('Á'))
    }

    @Test
    fun isDigit_isOK() {
        assertTrue(isDigit('0'))
        assertTrue(isDigit('9'))
        assertTrue(isDigit('4'))

        assertFalse(isDigit('a'))
        assertFalse(isDigit('#'))
    }
    @Test
    fun countLetters1_isOK(){
        assertEquals(6, countLetters1("Kotlin 2.0"))
        assertEquals(4, countLetters1("Isel-2026"))
        assertEquals(2, countLetters1("Olá!"))
        assertEquals(0,countLetters1(""))
        assertEquals(0,countLetters1("2026-12-25"))
    }

    @Test
    fun countDigits1_isOK() {
        assertEquals(2, countDigits1("Kotlin 2.0"))
        assertEquals(4, countDigits1("ISEL-2026"))
        assertEquals(3, countDigits1("a1b2c3"))
        assertEquals(0, countDigits1("abc"))
        assertEquals(0, countDigits1(""))
    }

    @Test
    fun count_isOK(){
        assertEquals(8, count("2026-12-04", ::isDigit))
        assertEquals(0, count("2026-12-04", ::isAlpha))
        assertEquals(4, count("ISEL-2026", ::isDigit))
        assertEquals(6, count("Kotlin 2.0", ::isAlpha))
        assertEquals(2 , count("Hello World", ::isUpperCase))
        assertEquals(2 , count("a b c") { it == ' ' })
        assertEquals(0, count("", ::isAlpha))
    }

    @Test
    fun countLetters2_isOK(){
        assertEquals(6, countLetters2("Kotlin 2.0"))
        assertEquals(4, countLetters2("Isel-2026"))
        assertEquals(2, countLetters2("Olá!"))
        assertEquals(0,countLetters2(""))
        assertEquals(0,countLetters2("2026-12-25"))
    }

    @Test
    fun countDigits2_isOK() {
        assertEquals(2, countDigits2("Kotlin 2.0"))
        assertEquals(4, countDigits2("ISEL-2026"))
        assertEquals(3, countDigits2("a1b2c3"))
        assertEquals(0, countDigits2("abc"))
        assertEquals(0, countDigits2(""))
    }

    @Test
    fun isUpperCase_isOK(){
        assertTrue(isUpperCase('K'))
        assertFalse(isUpperCase('k'))
        assertFalse(isUpperCase('7'))
        assertFalse(isUpperCase('Á'))
        assertFalse(isUpperCase('@'))
        assertFalse(isUpperCase('['))
    }
}