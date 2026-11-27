import pt.isel.canvas.*

/**
 * The hero is represented by an Actor with a cell and a direction.
 * The hero can move in the four cardinal directions with the arrow keys.
 * Hero cant move outside the grid.
 * Uses Actor.kt
 */
fun main() {
    onStart {
        Canvas(COLS*CELL_SIDE, ROWS*CELL_SIDE, BLACK).startActor()
    }
    onFinish {  }
}

private fun Canvas.startActor() {
    var actor = Actor(Cell(ROWS/2, COLS/2), Dir.DOWN)
    drawArena(actor)
    onKeyPressed { key ->
        val dir = dirOf(key) ?: return@onKeyPressed
        actor = actor.moveTo(dir)
        drawArena(actor)
    }
}

private fun Canvas.drawArena(a: Actor) {
    erase()
    drawGrid()
    drawActor(a)
}
