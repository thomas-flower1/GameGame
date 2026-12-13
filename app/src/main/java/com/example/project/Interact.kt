package com.example.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Dpad(game: GameManager){

    // Defining the full screen
    Box(
        modifier = Modifier
            .fillMaxSize()
    )
    {
        // Box for the whole dpad - used to positon it on the screen
        Box(
            modifier = Modifier
                .offset(28.dp, 550.dp)

        ) {

            Column(

            ) {
                // First row
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                ) {
                    Button(
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(0.dp),
                        onClick = {


                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowUp,
                            contentDescription = "Move up",

                            )
                    }
                }


                // The middle row
                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                ) {
                    Button(
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(0.dp),
                        onClick = {
                            handle_left(game)

                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Move Left",

                            )

                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Button(
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(0.dp),
                        onClick = {
                            handle_right(game)

                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Move Right",

                            )

                    }




                }

                // The last row
                Row(

                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier
                        .fillMaxWidth(0.5f)


                ) {

                    Button(
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(0.dp),
                        onClick = {


                        }
                    ) {
                        Icon(
                            imageVector =  Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Move up",

                            )

                    }
                }



            }

            // Creating the select buttons
            Box(
                modifier = Modifier
                    .padding(start = game.SCREEN_WIDTH * 0.65f)
            ) {
                Button(
                    onClick = {
                        handler_a(game)
                    },
                    modifier = Modifier
                        .size(48.dp),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                ) {
                    Text("A")
                }

            }
        }
    }
}


fun handle_left(game: GameManager) {

    if(game.GAME_STATE == GameState.ACTION || game.GAME_STATE == GameState.ATTACK){
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0) 3 else game.INTERACT_INDEX - 1
    }


}

fun handle_right(game: GameManager){
    if(game.GAME_STATE == GameState.ACTION || game.GAME_STATE == GameState.ATTACK) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 3) 0 else game.INTERACT_INDEX + 1
    }
}

fun handler_a(game: GameManager) {
    if(game.GAME_STATE == GameState.ACTION) {
        when(game.INTERACT_INDEX) {
            0 -> game.GAME_STATE = GameState.ATTACK
            1 -> game.GAME_STATE = GameState.SPELL
            2 -> game.GAME_STATE = GameState.ITEM
            3 -> game.GAME_STATE = GameState.RUN
        }
        game.PREV_GAME_STATE = GameState.ACTION
    }

     else if(game.GAME_STATE == GameState.ATTACK) {
        when(game.INTERACT_INDEX) {
            0 -> ENEMY.HEALTH -= 0.2f
            1 -> ENEMY.HEALTH  -= 0.1f
        }

        game.GAME_STATE = GameState.TASK
        game.PREV_GAME_STATE = GameState.ATTACK
    }

    else if(game.GAME_STATE == GameState.TASK) {

        // Activate Jump and make sure no double jump
        if(!(game.PLAYER_STATE == PlayerState.JUMP)) {
            game.PLAYER_STATE =PlayerState.JUMP
        }

//        game.GAME_STATE = GameState.DIALOGUE
    }

    else if (game.GAME_STATE == GameState.DIALOGUE) {
        game.GAME_STATE = GameState.ACTION
    }

}