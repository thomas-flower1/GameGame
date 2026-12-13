package com.example.project

import androidx.compose.foundation.background
import androidx.compose.runtime.Composable

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.project.ui.theme.pixelOperator

@Composable
fun menu(game: GameManager, text: List<String>, index: Int, vertical: Boolean = true) {
    // TODO update the function params
    // Function that displays the meus for moves, saving etc
    val verticalPadding = game.SCREEN_HEIGHT * 0.32f

    // This is like the icon
    if (vertical) {
        // TODO

    } else {


        // Outline box
        Box(
            modifier = Modifier
                .padding(top=verticalPadding, start=game.SCREEN_WIDTH * 0.5f)
                .width(game.SCREEN_WIDTH * 0.5f)
                .border(2.dp, Color.Black)
                .background(Color.White)

        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {

                // Drawing the options in a grid
                var current_index: Int = 0
                for(i in 0 until 2) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        for(j in 0 until 2) {
                            var current_text: String = text[current_index]
                            if (index == current_index) {
                              current_text = "> " + current_text
                            }
                            Text(text=current_text, fontFamily = pixelOperator)
                            current_index += 1
                        }
                    }

                }

            }

        }
    }

}

@Composable
fun draw_window(game: GameManager, vertical_padding: Dp, window_height: Dp) {
    // Function that draws the game window border

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top=vertical_padding),
        contentAlignment = Alignment.TopCenter

    ) {
        Box(
            modifier = Modifier
                .width(game.SCREEN_WIDTH * 0.99F)
                .height(window_height)
                .border(1.dp, Color.Black)
                .background(Color.White)
        )

    }
}


