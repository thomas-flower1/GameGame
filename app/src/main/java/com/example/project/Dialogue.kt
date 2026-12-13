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
fun dialogue(game: GameManager, text: String, delay_duration: Long){

    var currentString by remember {mutableStateOf("")}
    val verticalPadding = game.SCREEN_HEIGHT * 0.375f // have it so that the text prints 30% down from the top

    // This starts a new coroutine that runs in the background
    LaunchedEffect(text) {
        for((index, char) in text.withIndex()) {
            currentString = currentString + char
            delay(delay_duration)
        }
    }

            Text(
                modifier = Modifier
                    .padding(10.dp),
                fontFamily = pixelOperator,
                fontSize = game.FONT_SIZE,
                text=currentString
            )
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
fun tutorial(game: GameManager, context: Context) {
    val lines: List<String> = context.assets.open("tutorial.txt")
        .bufferedReader()
        .use { it.readLines() }

    val ranges = mutableListOf<Int>()
    for((i, line) in lines.withIndex()) {
        if (line.startsWith("-")) {
            ranges.add(i)
        }

    }

    val start = if(game.TUTORIAL_INDEX == 0) 0 else ranges[game.TUTORIAL_INDEX - 1] + 1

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
                text = lines.subList(start, ranges[game.TUTORIAL_INDEX]).joinToString("\n"),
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