import pt.isel.canvas.*

// Represents a position in the grid.
data class Cell(val row: Int, val col: Int)

/**
 * Represents the four cardinal directions.
 * Each direction has a row and column offset and a key code.
 * Ordinal is used to select the sprite for the hero.
 */
enum class Dir( val dRow: Int, val dCol: Int, val keyCode: Int) {
    DOWN(1, 0, DOWN_CODE),
    LEFT(0, -1, LEFT_CODE),
    RIGHT(0, 1, RIGHT_CODE),
    UP(-1, 0, UP_CODE),
}

/**
 * Returns the direction corresponding to the given key event.
 * If the key event does not correspond to a direction, returns null.
 */
fun dirOf(event: KeyEvent): Dir? =
    Dir.entries.find { it.keyCode == event.code}

/**
 * Moves the cell in the given direction, if the new position is within the grid.
 * If the new position is outside the grid, returns the original cell.
 */
fun Cell.moveTo(dir: Dir): Cell {
    val r = row + dir.dRow
    val c = col + dir.dCol
    val inGrid = r in 0..<ROWS && c in 0..<COLS
    return if (inGrid) Cell(r, c) else this
}