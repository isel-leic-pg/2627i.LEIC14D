enum class Suit(val sym: Char) { H('♥'), D('♦'),
                                 C('♣'), S('♠') }
data class Card(val value: Char, val suit: Suit)

const val VALUES = "234567JQKA"
//                  0123456789
val hand = listOf(Card('A',Suit.H), Card('J',Suit.S),
                  Card('4',Suit.C), Card('X',Suit.S))

fun validCard( card: Card):Boolean {
    return card.value in VALUES
}

fun Card.toText(): String{
    if (!validCard(this))
        return "??"
    return this.value.toString() + this.suit.sym
}

// isBetterThan() indica se a carta é melhor que outra, indicada como parâmetro.
// A carta só é melhor se:
//   1. for do mesmo naipe que a outra
//   2. o seu valor está mais à direita em VALUES do que o valor da outra
//   3. se ambas forem válidas.

fun Card.isBetterThan(other: Card): Boolean{
    if (!validCard(this) || !validCard(other)) return false
    if (this.suit!=other.suit) return false
    return (VALUES.indexOf(this.value) > VALUES.indexOf(other.value))
}

fun main(){

    // println(hand.map{ it.toText() }) // escreve: [A♥, J♠, 4♣, ??]
    println(VALUES.indexOf('5'))

    println(VALUES.indexOf('K'))
    println(VALUES.indexOf('A'))


    println(hand.map{ Card('K',Suit.C).isBetterThan(it) })
    // será [false, false, true]

}