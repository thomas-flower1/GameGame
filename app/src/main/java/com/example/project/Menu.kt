package com.example.project

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.runtime.Composable

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.pixelOperator




@Composable
fun Bordered_Box(game: GameManager, content: @Composable BoxScope.() -> Unit) {
    val shape = CutCornerShape(4.dp)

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

@Composable
fun Action(game: GameManager, entity: Entity) {
    draw_health(game, entity.ENEMY_HEALTH, "enemy")
    draw_health(game, entity.PLAYER_HEALTH, "player")

    Box(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.32f)
            .background(Color.White)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Bordered_Box(game) {


            // TODO LOGIC FOR THE DIFFERENT ACTIONS
            draw_action(game, game.ACTIONS, game.INDEX)
        }
    }
}




@Composable
fun draw_action(game: GameManager, text: MutableList<String>, index: Int) {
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
fun Handle_Vertical_Menus(game: GameManager, quiz: Quiz) {
    val vertical_padding = game.SCREEN_HEIGHT * 0.08f
    Box(
        modifier = Modifier
            .padding(top = vertical_padding)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .border(1.dp, Color.Black, CutCornerShape(4.dp))
                .background(Color.White)
                .width(game.SCREEN_WIDTH * 0.65f)
                .height((game.SCREEN_HEIGHT * 0.35f))
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .border(2.dp, Color.Black, CutCornerShape(4.dp))
                    .width(game.SCREEN_WIDTH * 0.7f)
                    .height((game.SCREEN_HEIGHT * 0.35f))
                    .padding(2.dp),


                ) {
                    // DRAWING THE SCREENS
                    if(game.GAME_STATE == GameState.TASK) {
                        quiz.Draw()


                    }

                    }

            }
        }
    }


