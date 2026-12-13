package com.example.project


import android.content.Context
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.unit.IntOffset
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun draw_sprite(game: GameManager,context: Context, filename: String) {
    // Takes the ascii filename and print to a fixed location
    // Height and so fourth are set int hsi function

    val lines: List<String> = context.assets.open(filename)
        .bufferedReader()
        .use { it.readLines() }

    // Drawing the image
    Box(
        modifier = Modifier
            .padding(top=game.SCREEN_HEIGHT * 0.15F)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            modifier = Modifier
                .border(1.dp, Color.Black)
                .padding(4.dp)
                .background(Color.White),
            fontFamily = FontFamily.Monospace,
            fontSize = 3.sp,
            lineHeight = 3.sp,
            text = lines.joinToString("\n")
        )
    }

}

@Composable
fun draw_background(game: GameManager, context: Context) {
    val filename = "gradient.txt"
    val lines: List<String> = context.assets.open(filename)
        .bufferedReader()
        .use { it.readLines() }

    Box(
        modifier = Modifier
            .padding(top=game.SCREEN_HEIGHT * 0.15F)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            fontFamily = FontFamily.Monospace,
            fontSize = 6.sp,
            lineHeight = 5.sp,
            text = lines.joinToString("\n")
        )
    }




}

@Composable
fun jump_game(game: GameManager, task: TaskManager) {
    draw_window(game, game.SCREEN_HEIGHT * 0.35f, game.SCREEN_HEIGHT * 0.1f)
    draw_arrow(game, task)
    draw_player(game, task)

    // need to add another condition to check if all the arrows were dodged

    for (i in 0 until task.ARROW_X_COORDS.size){
        if(collision(game, task.ARROW_X_COORDS[i].value, task.ARROW_WIDTH, task.PLAYER_X_COORD, task.PLAYER_WIDTH)) {
            game.GAME_STATE = GameState.DIALOGUE
        }
    }

}


@Composable
fun draw_arrow(game: GameManager, task: TaskManager) {
    // Function for the arrow mini game
    val MAX = 10
    val MIN = 3
    task.COUNT =  Random.nextInt(MIN, MAX)


    for (i in 0 until task.ARROW_X_COORDS.size) {
        Text(
            modifier = Modifier
                .padding(top = game.SCREEN_HEIGHT * 0.4f)
                .offset { IntOffset(task.ARROW_X_COORDS[i].value.toInt(), 0) }
                .onSizeChanged{task.ARROW_WIDTH = it.width},
            text="^")
    }




        LaunchedEffect(Unit ) {
            repeat(task.COUNT){ i ->
                launch {task.ARROW_X_COORDS[i].animateTo(-400f, animationSpec = tween(4000, easing = LinearEasing))
                }

                delay(2000L)
            }
        }





    }






@Composable
fun draw_player(game: GameManager, task: TaskManager) {
    val JUMP_HEIGHT = -120f
    val PLAYER_Y_COORD = remember { Animatable(0f) }


    Text(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.4f)
            .onSizeChanged {task.PLAYER_WIDTH =  it.width}
            .offset { IntOffset(task.PLAYER_X_COORD.toInt(), PLAYER_Y_COORD.value.toInt()) },

        text = "<3"

    )

    // Increasing the y coord of the textbox
    if(game.PLAYER_STATE == PlayerState.JUMP) {
        LaunchedEffect(Unit) {
            PLAYER_Y_COORD.animateTo(JUMP_HEIGHT, animationSpec = tween(500, easing = LinearOutSlowInEasing))

            // RUNS AFTER THE ANIMATION
            game.PLAYER_STATE = PlayerState.FALL
        }
    }

    else if (game.PLAYER_STATE == PlayerState.FALL) {
        LaunchedEffect(Unit) {
            PLAYER_Y_COORD.animateTo(0f, animationSpec = tween(500, easing = FastOutLinearInEasing))
            game.PLAYER_STATE = PlayerState.DEFAULT
        }

    }
}

fun collision(game: GameManager, x_coord: Float, width: Int, player_x: Float, player_width: Int): Boolean {
    val overlap = player_x < x_coord + width && x_coord < player_x + player_width
    return overlap && game.PLAYER_STATE == PlayerState.DEFAULT
}



