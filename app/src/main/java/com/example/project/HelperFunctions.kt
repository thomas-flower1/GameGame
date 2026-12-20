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
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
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

// UI DRAWING
@Composable
fun Duck(game: GameManager) {
    Image(
        painter = painterResource(R.drawable.duck),
        contentDescription = null,
        modifier = Modifier
            .offset(game.WINDOW_WIDTH * 0.6f, game.WINDOW_HEIGHT * 0.2f)
            .size(
                width = 130.dp,
                height = 130.dp
            ),
        contentScale = ContentScale.FillBounds
    )
}


@Composable
fun Health(game: GameManager, entity: Entity) {
    Draw_Health(game, "DUCK", game.WINDOW_WIDTH * 0.05f, game.TOP_PADDING, entity.ENEMY_HEALTH)
    Draw_Health(
        game,
        "PLAYER",
        game.WINDOW_WIDTH * 0.6f,
        game.TOP_PADDING * 3f,
        entity.PLAYER_HEALTH
    )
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


// HELPER FUNCTIONS
@Composable
fun Bordered_Box(game: GameManager, content: @Composable BoxScope.() -> Unit) {
    val shape = CutCornerShape(4.dp)

    // Outer box: positions the panel on the screen
    Box(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.32f)
            .background(Color.White)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        // Double border
        Box(
            modifier = Modifier
                .width(game.SCREEN_WIDTH * 0.95f)
                .height(game.SCREEN_HEIGHT * 0.15f)
                .border(1.dp, Color.Black, shape)
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(2.dp, Color.Black, shape)
                    .padding(2.dp),
                content = content
            )
        }
    }
}

@Composable
fun Draw_Action(game: GameManager, text: MutableList<String>, index: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(1.dp)
    ) {

        // Drawing the options in a grid
        var current_index: Int = 0
        for (i in 0 until 2) {

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                for (j in 0 until 2) {
                    var current_text: String = try {
                        text[current_index]
                    } catch (e: IndexOutOfBoundsException) {
                        ""   // used if the index is invalid
                    }

                    if (index == current_index) {
                        current_text = "> " + current_text
                    }
                    Text(
                        text = current_text,
                        fontSize = game.FONT_SIZE,
                        fontFamily = pixelOperator,
                        modifier = Modifier.padding(start = 16.dp, top = 16.dp)
                    )
                    current_index += 1
                }
            }

        }

    }

}


@Composable
fun Type_Text(text: String, delayMs: Long): String {
    var current by remember(text) { mutableStateOf("") }

    LaunchedEffect(text) {
        current = ""
        for (char in text) {
            current += char
            delay(delayMs)
        }
    }

    return current
}


fun read_random(context: Context, filename: String): String {
    // Function that takes in a file, reads a random line and returns it
    // This is to randomly select enemy in kotlin

    val lines: List<String> = context.assets.open(filename)
        .bufferedReader()
        .use { it.readLines() }

    val random_index = Random.nextInt(lines.size)
    return lines[random_index]

}



