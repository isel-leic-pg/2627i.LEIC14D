import pt.isel.canvas.*

/**
 * The hero is represented by an Actor with animation (Hero).
 * When an arrow key is pressed, the hero starts moving in that direction and the animation changes accordingly.
 * The animation is updated every 200ms, the hero continues moving to target position.
 * Uses Hero.kt
 */
fun main() {
    onStart {
        Canvas(COLS*CELL_SIDE, ROWS*CELL_SIDE, BLUE).startHero()
    }
    onFinish {  }
}

private fun Canvas.startHero() {
    var hero = Hero(Actor(Cell(ROWS/2, COLS/2), Dir.DOWN), Anim.STAY)
    drawArena(hero)
    onKeyPressed { key ->
        hero = hero.startAnim(dirOf(key) ?: return@onKeyPressed)
        drawArena(hero)
    }
    onTimeProgress(200) {
        hero = hero.nextAnim()
        drawArena(hero)
    }
}

private fun Canvas.drawArena(h: Hero) {
    erase()
    drawGrid()
    drawHero(h)
}
