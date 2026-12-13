package com.example.project


import android.content.Context
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.pixelOperator
import kotlin.random.Random
import kotlin.random.nextInt

@Composable
fun quiz(game: GameManager, index: Int, context: Context){
    val quiz_count = 1 // change this later

    // 1. selects a random file
    val filename = "quiz" + Random.nextInt(1..quiz_count) + ".txt"

    // 2. Reads the file
    val lines: List<String> = context.assets.open(filename)
        .bufferedReader()
        .use { it.readLines() }

    val write_lines = lines.toMutableList()
    game.SOLUTION_LINE = write_lines.removeAt(write_lines.lastIndex).toInt() // the solution
    game.QUIZ_LENGTH = write_lines.size


    write_lines[index] = "> " + lines[index]

    // Display to the screen
    Text(
        text = write_lines.joinToString("\n"),
        fontSize = 18.sp,
        fontFamily = pixelOperator
    )



}

