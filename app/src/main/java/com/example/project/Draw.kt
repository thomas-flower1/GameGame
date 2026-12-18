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
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.IntOffset
import com.example.project.ui.theme.pixelOperator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.Dp
import com.example.project.ui.theme.vt323
import kotlin.random.Random



@Composable
fun jump_game(game: GameManager, task: TaskManager, entity: Entity) {
    draw_arrow(game, task)
    draw_player(game, task, entity)

    // need to add another condition to check if all the arrows were dodged

    for (i in 0 until task.ARROW_X_COORDS.size){
        if(collision(entity, task.ARROW_X_COORDS[i].value, task.ARROW_WIDTH, task.PLAYER_X_COORD, task.PLAYER_WIDTH)) {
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
                .onSizeChanged { task.ARROW_WIDTH = it.width },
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
fun draw_player(game: GameManager, task: TaskManager, entity: Entity) {
    val JUMP_HEIGHT = -120f
    val PLAYER_Y_COORD = remember { Animatable(0f) }


    Text(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.4f)
            .onSizeChanged { task.PLAYER_WIDTH = it.width }
            .offset { IntOffset(task.PLAYER_X_COORD.toInt(), PLAYER_Y_COORD.value.toInt()) },

        text = "<3"

    )

    // Increasing the y coord of the textbox
    if(entity.PLAYER_STATE == PlayerState.JUMP) {
        LaunchedEffect(Unit) {
            PLAYER_Y_COORD.animateTo(JUMP_HEIGHT, animationSpec = tween(500, easing = LinearOutSlowInEasing))

            // RUNS AFTER THE ANIMATION
            entity.PLAYER_STATE = PlayerState.FALL
        }
    }

    else if (entity.PLAYER_STATE == PlayerState.FALL) {
        LaunchedEffect(Unit) {
            PLAYER_Y_COORD.animateTo(0f, animationSpec = tween(500, easing = FastOutLinearInEasing))
            entity.PLAYER_STATE = PlayerState.DEFAULT
        }

    }
}

fun collision(entity: Entity, x_coord: Float, width: Int, player_x: Float, player_width: Int): Boolean {
    val overlap = player_x < x_coord + width && x_coord < player_x + player_width
    return overlap && entity.PLAYER_STATE == PlayerState.DEFAULT
}


@Composable
fun Title_Screen(game: GameManager) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            Image(
                painter = painterResource(R.drawable.title),
                contentDescription = null,
                modifier = Modifier
                    .padding(top = game.TOP_PADDING)
                    .size(
                        width = game.WINDOW_WIDTH,
                        height = game.WINDOW_HEIGHT
                    ),
                contentScale = ContentScale.FillBounds
            )
        }
    }

@Composable
fun Duck(game: GameManager){
    Image(
        painter = painterResource(R.drawable.duck),
        contentDescription = null,
        modifier = Modifier
            .offset(game.WINDOW_WIDTH * 0.6f, game.WINDOW_HEIGHT * 0.2f)
//            .border(2.dp, Color.Black)
            .size(
                width = 130.dp,
                height = 130.dp
            ),
        contentScale = ContentScale.FillBounds
    )
}

@Composable
fun Health(game: GameManager, entity: Entity) {
    Draw_Health(game,"DUCK", game.WINDOW_WIDTH * 0.05f, game.TOP_PADDING, entity.ENEMY_HEALTH)
    Draw_Health(game,"PLAYER", game.WINDOW_WIDTH * 0.6f, game.TOP_PADDING * 3f, entity.PLAYER_HEALTH)
}


@Composable
fun Draw_Health(game: GameManager, text: String, padding_x: Dp, padding_y: Dp, progress: Float) {
    Box(
        modifier = Modifier
            .width(game.WINDOW_WIDTH * 0.35f)
            .offset(x = padding_x, y = padding_y)
            .drawBehind {
                val stroke = 2.dp.toPx()

                // Left border
                drawLine(Color.Black, Offset(0f, size.height / 2), Offset(0f, size.height), stroke)

                // Bottom border
                drawLine(
                    Color.Black,
                    Offset(0f, size.height),
                    Offset(size.width, size.height),
                    stroke
                )

            }
            .padding(12.dp)


    ) {

            Column() {

                Row() {
                    Text(text = text, fontFamily = vt323, fontSize = game.FONT_SIZE)
                }

                // bottom row
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "HP: ", fontFamily = vt323, fontSize = game.FONT_SIZE)

                    LinearProgressIndicator(
                        drawStopIndicator = {},
                        progress = { progress },
                        color = Color.Black,
                        modifier = Modifier.border(1.dp, Color.Black),
                        trackColor = Color.White
                    )
                }

            }


        }
    }















