import pt.isel.canvas.*

// Constantes para a janela
const val WINDOW_WIDTH = 800
const val WINDOW_HEIGHT = 400
const val WINDOW_BK_COLOR = BLACK

const val N_ROWS = 5
const val N_COLS = 8
const val BORDER_COLOR = YELLOW

fun grid_draw(canvas: Canvas) {
    val x_width = WINDOW_WIDTH / N_COLS
    val y_height = WINDOW_HEIGHT / N_ROWS
    for (row in 0 until N_ROWS)
        for (col in 0 until N_COLS) {
             canvas.drawRect(x_width * col, row*y_height, x_width, y_height,
                             BORDER_COLOR, 2)
      }
}
fun main() {
    onStart {
        val arena = Canvas(WINDOW_WIDTH, WINDOW_HEIGHT, WINDOW_BK_COLOR)
        grid_draw(arena)
        // Imagem completa
        arena.drawImage("invaders.png", 150,150)

        // Mostra o 1º alien
        arena.drawImage("invaders.png|0,0,112,80", 600,100)

        // Mostra o 12º alien
        arena.drawImage("invaders.png|112,160,112,80", 700,100)

    }
    onFinish {  }

}
