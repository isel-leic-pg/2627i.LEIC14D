import pt.isel.canvas.Canvas
import Anim.*

// Represents a hero in the grid, with an actor and an animation step.
data class Hero(val actor: Actor, val step: Anim)

// Represents the four animation status for the hero.
enum class Anim(val spriteOfs: Int, val cellOfs: Int) {
    STAY(1,0),   // The hero is not moving.
    START(2,-3), MIDDLE(1,-2), FINISH(0,-1)
}

/**
 * Starts the animation for the hero in the given direction.
 * If the hero is already moving, does nothing.
 * If the hero can move to the new position, starts the animation.
 */
fun Hero.startAnim(dir: Dir): Hero =
    if (step != STAY) this
    else {
        val a = actor.moveTo(dir)
        Hero(a, if (a.pos!=actor.pos) START else STAY)
    }

/**
 * Updates the animation for the hero.
 * If the hero is not moving, does nothing.
 */
fun Hero.nextAnim(): Hero =
    copy(step = when (step) {
        STAY -> STAY
        START -> MIDDLE
        MIDDLE -> FINISH
        FINISH -> STAY
    } )

/**
 * Draws the hero on the canvas.
 * The hero is represented by a sprite, which is drawn at the hero's position.
 * The sprite is selected based on the hero's direction and animation step.
 * The hero's position is updated based on the animation step.
 */
fun Canvas.drawHero(h: Hero) {
    val delta = h.step.cellOfs * CELL_SIDE / 4
    val x = h.actor.pos.col * CELL_SIDE + delta * h.actor.dir.dCol
    val y = h.actor.pos.row * CELL_SIDE + delta * h.actor.dir.dRow
    val ySprite = SPRITE_SIDE * h.actor.dir.ordinal
    val xSprite = SPRITE_SIDE * h.step.spriteOfs
    drawImage("hero|$xSprite,$ySprite,$SPRITE_SIDE,$SPRITE_SIDE", x, y, CELL_SIDE, CELL_SIDE)
}

