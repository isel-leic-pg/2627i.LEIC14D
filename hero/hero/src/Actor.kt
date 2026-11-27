import pt.isel.canvas.Canvas

// Represents an actor in the grid, with a position and a direction.
data class Actor(val pos: Cell, val dir: Dir)

/**
 * Moves the actor in the given direction.
 * If the new position is outside the grid, returns the original actor turned to the new direction.
 */
fun Actor.moveTo(dir: Dir): Actor =
    Actor(pos.moveTo(dir), dir)

const val SPRITE_SIDE = 48

/**
 * Draws the actor on the canvas.
 * The actor is represented by a sprite, which is drawn at the actor's position.
 * The sprite is selected based on the actor's direction.
 */
fun Canvas.drawActor(a: Actor) {
    val x = a.pos.col * CELL_SIDE
    val y = a.pos.row * CELL_SIDE
    val ySprite = SPRITE_SIDE * a.dir.ordinal
    drawImage("hero|$SPRITE_SIDE,$ySprite,$SPRITE_SIDE,$SPRITE_SIDE", x, y, CELL_SIDE, CELL_SIDE)
}
