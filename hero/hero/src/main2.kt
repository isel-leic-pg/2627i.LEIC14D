import pt.isel.canvas.*

/**
 * The hero is represented by a cell in the grid.
 * The hero can move in the four cardinal directions with the arrow keys.
 * Hero cant move outside the grid.
 * Uses Cell.kt
 */
fun main() {
    onStart {
        val canvas = Canvas(COLS * CELL_SIDE, ROWS * CELL_SIDE, BLACK)
        var pos = Cell(ROWS / 2, COLS / 2)
        canvas.drawArena(pos)
        canvas.onKeyPressed { key ->
            val dir = dirOf(key)
            if (dir != null) {
                pos = pos.moveTo(dir)
                canvas.drawArena(pos)
            }
        }
    }
    onFinish {  }
}

private fun Canvas.drawArena(pos: Cell) {
    erase()
    drawGrid()
    val x = pos.col * CELL_SIDE
    val y = pos.row * CELL_SIDE
    drawImage("hero|48,0,48,48", x, y, CELL_SIDE, CELL_SIDE)
}