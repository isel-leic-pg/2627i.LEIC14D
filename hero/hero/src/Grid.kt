import pt.isel.canvas.*

// Constants for the grid
const val CELL_SIDE = 64
const val ROWS = 6
const val COLS = 8

/**
 * Draws the grid on the canvas.
 */
fun Canvas.drawGrid() {
    for (y in 0..height step CELL_SIDE)
        drawLine(0, y, width, y, YELLOW)
    for (x in 0..width step CELL_SIDE)
        drawLine(x, 0, x, height, YELLOW)
}

