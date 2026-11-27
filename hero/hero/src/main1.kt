import pt.isel.canvas.*

/**
 * Displays a grid and a hero image in the center.
 * Uses Grid.kt
 */
fun main() {
    onStart {
        val canvas = Canvas(COLS * CELL_SIDE, ROWS * CELL_SIDE, BLACK)
        canvas.drawGrid()
        val x = COLS / 2 * CELL_SIDE
        val y = ROWS / 2 * CELL_SIDE
        canvas.drawImage("hero|48,0,48,48", x, y, CELL_SIDE, CELL_SIDE)
    }
    onFinish {  }
}

