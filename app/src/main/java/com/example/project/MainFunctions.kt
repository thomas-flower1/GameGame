package com.example.project

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.pixelOperator
import com.example.project.ui.theme.vt323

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

    val start = if (game.INDEX == 0) 0 else ranges[game.INDEX - 1] + 1
    val end = ranges[game.INDEX]


    Box(
        modifier = Modifier
            .padding(top = game.TOP_PADDING)
            .width(game.WINDOW_WIDTH)
            .height(game.WINDOW_HEIGHT),
    ) {
        Text(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(10.dp),
            text = lines.subList(start, end).joinToString("\n"),
            fontFamily = vt323,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )

        Text(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(10.dp),
            text = "PRESS A TO CONTINUE",
            fontFamily = vt323,
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
    }

}

@Composable
fun Dialogue(game: GameManager, context: Context, filename: String, entity: Entity) {
    val text = remember { read_random(context, filename) }
    val current_string = Type_Text(text, game.DIALOGUE_DELAY)

    // Helper functions
    Duck(game)
    Health(game, entity)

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
                text = current_string
            )
        }
    }
}

@Composable
fun Action(game: GameManager, entity: Entity) {

    // helper functions
    Duck(game)
    Health(game, entity)

    Box(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.32f)
            .background(Color.White)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Bordered_Box(game) {
            if (entity.PLAYER_STATE == PlayerState.ATTACK) {
                Draw_Action(game, game.ATTACKS, game.INDEX)

            } else if (entity.PLAYER_STATE == PlayerState.ITEM) {
                // need to create the list of strings to display
                val item_strings = mutableListOf<String>()

                for (item in game.ITEMS) {
                    item_strings.add("${item.name}x${item.quantity}")
                }


                Draw_Action(game, item_strings, game.INDEX)

                // if the player state is run
            } else if (entity.PLAYER_STATE == PlayerState.RUN) {
                Draw_Action(game, mutableListOf("Yes", "No"), game.INDEX)

            } else {
                Draw_Action(game, game.ACTIONS, game.INDEX)
            }
        }
    }
}

@Composable
fun Display_Dialogue(game: GameManager, entity: Entity, text: String) {
    Duck(game)
    Health(game, entity)

    val current_string = Type_Text(text, game.DIALOGUE_DELAY)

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
                text = current_string
            )
        }
    }

}


@Composable
fun Correct_Incorrect_Dialogue(game: GameManager, entity: Entity) {
    val text =
        remember { if (entity.PLAYER_STATE == PlayerState.CORRECT) "HAPPY QUACK QUACKKK" else "UNHAPPY QUACK QUACKK QUACKK" }
    Display_Dialogue(game, entity, text)
}

@Composable
fun Item_Dialogue(game: GameManager, entity: Entity) {
    val text =
        remember { if (entity.PLAYER_STATE == PlayerState.ITEM_SUCCESS) "ITEM HEALED YOU!" else "NO ITEM LEFT!" }
    Display_Dialogue(game, entity, text)
}

@Composable
fun Attack_Dialogue(game: GameManager, entity: Entity) {
    val text = remember { "QUACK OUCH QUACK" }
    Display_Dialogue(game, entity, text)

}

@Composable
fun Game_Over(game: GameManager, entity: Entity) {
    // Attack = 1 point
    // Enemy defeated = 20 points

    Box(
        modifier = Modifier
            .padding(top = game.TOP_PADDING)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("GAME OVER", fontFamily = vt323, fontSize = game.FONT_SIZE * 2)

            Row() {
                Column(
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier
                        .weight(1f)
                        .padding(20.dp)
                ) {
                    Text(
                        "ATTACKS x${entity.ATTACK_COUNT}",
                        fontFamily = vt323,
                        fontSize = game.FONT_SIZE
                    )
                    Text(
                        "ENEMIES DEFEATED x${entity.ENEMIES_DEFEATED}",
                        fontFamily = vt323,
                        fontSize = game.FONT_SIZE
                    )
                    Text("TOTAL", fontFamily = vt323, fontSize = game.FONT_SIZE)
                    Text("HIGH SCORE", fontFamily = vt323, fontSize = game.FONT_SIZE)
                }

                // Column 2: values
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(20.dp),
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        "${entity.ATTACK_COUNT * 1}pts",
                        fontFamily = vt323,
                        fontSize = game.FONT_SIZE
                    )
                    Text(
                        "${entity.ENEMIES_DEFEATED * 20}pts",
                        fontFamily = vt323,
                        fontSize = game.FONT_SIZE
                    )
                    Text(
                        "${entity.ATTACK_COUNT * 1 + entity.ENEMIES_DEFEATED * 20}pts",
                        fontFamily = vt323,
                        fontSize = game.FONT_SIZE
                    )
                    Text(
                        "0pts",
                        fontFamily = vt323,
                        fontSize = game.FONT_SIZE
                    ) // your saved high score
                }

            }
        }
    }

}