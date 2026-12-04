fun isAlpha(ch: Char): Boolean =  isUpperCase(ch) || isLowerCase(ch)

fun isDigit(ch: Char) = (ch in '0'..'9')

fun isUpperCase(ch: Char) = ch in 'A'..'Z'

fun isLowerCase(ch: Char) = ch in 'a'..'z'


fun countLetters1(s: String): Int{
    var count = 0
    var i = 0
    while (i<s.length)
        if (isAlpha(s[i++])) count++
    return count
}

fun countDigits1(s: String): Int{
    var count=0
    for (ch in s)
        if (isDigit(ch)) ++count
    return count
}
// Recebe uma string s e uma função condition,
// que recebe um caráter e devolve um Boolean.
// A função count devolve o número de carateres de s para os quais
// condition devolve true.
fun count(s: String, condition: (Char) -> Boolean): Int{
    var count = 0
    for (ch in s)
        if (condition(ch)) count++
    return count
}

fun countLetters2(s: String) : Int {
    return count(s, ::isAlpha)
}
fun countDigits2(s: String) = count(s, ::isDigit)