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
                                handle_up(game)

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
                            handle_down(game)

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
    // need to make a difference between these two now
    if(game.GAME_STATE == GameState.ACTION){
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0) game.ACTIONS.size - 1 else game.INTERACT_INDEX - 1
    } else if (game.GAME_STATE == GameState.ATTACK|| game.GAME_STATE == GameState.ITEM) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0) game.ATTACKS.size - 1 else game.INTERACT_INDEX - 1

    }

}

fun handle_right(game: GameManager){
    if(game.GAME_STATE == GameState.ACTION) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == game.ACTIONS.size - 1) 0 else game.INTERACT_INDEX + 1
    } else if(game.GAME_STATE == GameState.ATTACK || game.GAME_STATE == GameState.ITEM) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == game.ATTACKS.size - 1) 0 else game.INTERACT_INDEX + 1
    }
}

fun handle_up(game: GameManager) {
    if(game.GAME_STATE == GameState.ACTION) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0) 2 else 0 // ugly hardcoded hmm
    } else if (game.GAME_STATE == GameState.ATTACK || game.GAME_STATE == GameState.ITEM) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0 || game.INTERACT_INDEX == 1) game.INTERACT_INDEX + 2 else game.INTERACT_INDEX - 2

    } else if (game.GAME_STATE == GameState.TASK) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0) game.QUIZ_LENGTH - 1 else game.INTERACT_INDEX - 1
    }

}

fun handle_down(game: GameManager) {
    if(game.GAME_STATE == GameState.ACTION) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0) 2 else 0
    } else if (game.GAME_STATE == GameState.ATTACK || game.GAME_STATE == GameState.ITEM) {
        game.INTERACT_INDEX = if (game.INTERACT_INDEX == 0 || game.INTERACT_INDEX == 1) game.INTERACT_INDEX + 2 else game.INTERACT_INDEX - 2
    } else if (game.GAME_STATE == GameState.TASK) {
        game.INTERACT_INDEX =
            if (game.INTERACT_INDEX == game.QUIZ_LENGTH - 1) 0 else game.INTERACT_INDEX + 1
    }
}



fun handler_a(game: GameManager) {
    if(game.GAME_STATE == GameState.ACTION) {
        when(game.INTERACT_INDEX) {
            0 -> game.GAME_STATE = GameState.ATTACK
            1 -> game.GAME_STATE = GameState.ITEM
            2 -> game.GAME_STATE = GameState.RUN
        }
        game.PREV_GAME_STATE = GameState.ACTION
        game.INTERACT_INDEX = 0
    }

     else if(game.GAME_STATE == GameState.ATTACK) {
        when(game.INTERACT_INDEX) {
            0 -> ENEMY.HEALTH -= 1
            1 -> ENEMY.HEALTH  -= 1
            2 -> ENEMY.HEALTH  -= 1
            3 -> ENEMY.HEALTH  -= 1
        }

        game.GAME_STATE = GameState.DIALOGUE
        game.PREV_GAME_STATE = GameState.ATTACK
        game.INTERACT_INDEX = 0
    }

    else if (game.GAME_STATE == GameState.ITEM) {
        when(game.INTERACT_INDEX) {
            0 -> if (PLAYER.HEALTH < PLAYER.MAX_HEALTH) PLAYER.HEALTH += 1
            1 -> if (PLAYER.HEALTH < PLAYER.MAX_HEALTH) PLAYER.HEALTH += 1
            2 -> if (PLAYER.HEALTH < PLAYER.MAX_HEALTH) PLAYER.HEALTH += 1
            3 -> if (PLAYER.HEALTH < PLAYER.MAX_HEALTH) PLAYER.HEALTH += 1
        }

        game.GAME_STATE = GameState.DIALOGUE
        game.INTERACT_INDEX = 0
    }

    else if (game.GAME_STATE == GameState.DIALOGUE) {
        game.GAME_STATE = GameState.TASK
    }

    else if (game.GAME_STATE == GameState.TASK) {

        // need to check the solution
        // will move away from this as we add more types of quizzes
        if(game.INTERACT_INDEX != game.SOLUTION_LINE - 1) {
            PLAYER.HEALTH -= 1
        }

        game.GAME_STATE = GameState.ACTION

    }

    else if (game.GAME_STATE == GameState.TUTORIAL) {
        if(game.TUTORIAL_INDEX < 2) game.TUTORIAL_INDEX ++ else game.GAME_STATE = GameState.ACTION
    }

//    else if(game.GAME_STATE == GameState.TASK) {
//
//        // Activate Jump and make sure no double jump
//        if(!(game.PLAYER_STATE == PlayerState.JUMP)) {
//            game.PLAYER_STATE =PlayerState.JUMP
//        }
//
////        game.GAME_STATE = GameState.DIALOGUE
//    }
//
//    else if (game.GAME_STATE == GameState.DIALOGUE) {
//        game.GAME_STATE = GameState.ACTION
   // }

}