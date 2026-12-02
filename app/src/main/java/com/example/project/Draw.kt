package com.example.project

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.pixelOperator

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

