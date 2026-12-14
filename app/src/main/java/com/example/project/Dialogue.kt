package com.example.project

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import com.example.project.ui.theme.pixelOperator
import kotlin.random.Random
import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.vt323


@Composable
fun Dialogue(game: GameManager, context: Context, filename: String, entity: Entity){
    val text = remember {read_random(context, filename)}
    var currentString by remember {mutableStateOf("")}

    draw_health(game, entity.ENEMY_HEALTH, "enemy")
    draw_health(game, entity.PLAYER_HEALTH, "player")
    Duck(game)




    // This starts a new coroutine that runs in the background
    LaunchedEffect(text) {
        for((index, char) in text.withIndex()) {
            currentString = currentString + char
            delay(game.DIALOGUE_DELAY)
        }
    }

    // Drawing the outline box
    Box(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.32f)
            .background(Color.White)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Bordered_Box(game) {
            Text(
                modifier = Modifier
                    .padding(10.dp),
                fontFamily = pixelOperator,
                fontSize = game.FONT_SIZE,
                text=currentString
            )
        }
    }
}


fun read_random(context: Context, filename: String) : String {
    // Function that takes in a file, reads a random line and returns it
    // This is to randomly select enemy in kotlin

    val lines: List<String> = context.assets.open(filename)
        .bufferedReader()
        .use { it.readLines() }

    val random_index = Random.nextInt(lines.size)
    return lines[random_index]

}
@Composable
fun Tutorial(game: GameManager, context: Context) {

    // Prevents from being read each time we press A
    val lines = remember {
        context.assets.open("tutorial.txt")
            .bufferedReader()
            .use { it.readLines() }
    }

    // Same here
    val ranges = remember(lines) {
        lines.indices.filter { lines[it].startsWith("-") }
    }

    // will throw an error it index out of range
    check(game.INDEX < ranges.size) {
        "TUTORIAL_INDEX ${game.INDEX} is out of range"
    }

    val start = if(game.INDEX == 0) 0 else ranges[game.INDEX - 1] + 1
    val end = ranges[game.INDEX]


    Box(
        modifier = Modifier
            .padding(top=game.TOP_PADDING)
            .width(game.WINDOW_WIDTH)
            .height(game.WINDOW_HEIGHT),

    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                modifier = Modifier
                    .padding(10.dp),
                text = lines.subList(start, end).joinToString("\n"),
                fontFamily = vt323,
                fontSize = 20.sp,
                textAlign = TextAlign.Center

            )
            Text(
                modifier = Modifier
                    .padding(10.dp),
                text = "PRESS A TO CONTINUE",
                fontFamily = vt323,
                fontSize = 20.sp,
                textAlign = TextAlign.Center
            )
        }
    }

}