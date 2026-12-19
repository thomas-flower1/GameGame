package com.example.project

import android.util.Log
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun Dpad(game: GameManager, quiz: Quiz, entity: Entity) {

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
                            handle_up(game, quiz, entity)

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
                            handle_left(game, quiz, entity)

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
                            handle_right(game, quiz, entity)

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
                            handle_down(game, quiz, entity)

                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.KeyboardArrowDown,
                            contentDescription = "Move up",

                            )

                    }
                }


            }

            // Creating the select buttons
            Box(
                modifier = Modifier
                    .padding(start = game.SCREEN_WIDTH * 0.6f)
                    .size(width = 110.dp, height = 90.dp)
            ) {
                // A: top right
                Button(
                    onClick = { handler_a(game, quiz, entity) },
                    modifier = Modifier
                        .size(48.dp)
                        .align(Alignment.TopEnd),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                ) {
                    Text("A")
                }

                // B: bottom left
                Button(
                    onClick = { handler_b(game, quiz, entity) },
                    modifier = Modifier
                        .size(48.dp)
                        .align(Alignment.BottomStart),
                    shape = CircleShape,
                    contentPadding = PaddingValues(0.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                ) {
                    Text("B")
                }
            }


        }
    }
}


fun handle_left(game: GameManager, quiz: Quiz, entity: Entity) {
    // need to make a difference between these two now
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        game.INDEX = if (game.INDEX <= 0) game.ATTACKS.size - 1 else game.INDEX - 1
    } else if (entity.PLAYER_STATE == PlayerState.RUN) {
        game.INDEX = if (game.INDEX == 0) 1 else 0
    } else if (game.GAME_STATE == GameState.ACTION) {
        game.INDEX = if (game.INDEX <= 0) game.ACTIONS.size - 1 else game.INDEX - 1
    }

}

fun handle_right(game: GameManager, quiz: Quiz, entity: Entity) {
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        game.INDEX = if (game.INDEX >= game.ATTACKS.size - 1) 0 else game.INDEX + 1
    } else if (entity.PLAYER_STATE == PlayerState.RUN) {
        game.INDEX = if (game.INDEX == 0) 1 else 0
    } else if (game.GAME_STATE == GameState.ACTION) {
        game.INDEX = if (game.INDEX == game.ACTIONS.size - 1) 0 else game.INDEX + 1
    }
}

fun handle_up(game: GameManager, quiz: Quiz, entity: Entity) {
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        game.INDEX = if (game.INDEX == 0 || game.INDEX == 1) game.INDEX + 2 else game.INDEX - 2
    } else if (game.GAME_STATE == GameState.ACTION) {
        game.INDEX = if (game.INDEX == 0) 2 else 0 // ugly hardcoded hmm
    } else if (game.GAME_STATE == GameState.TASK) {
        quiz.decrease_index()
    }

}

fun handle_down(game: GameManager, quiz: Quiz, entity: Entity) {
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        game.INDEX = if (game.INDEX == 0 || game.INDEX == 1) game.INDEX + 2 else game.INDEX - 2
    } else if (game.GAME_STATE == GameState.ACTION) {
        game.INDEX = if (game.INDEX == 0) 2 else 0
    } else if (game.GAME_STATE == GameState.TASK) {
        quiz.incease_index()
    }
}


fun handler_a(game: GameManager, quiz: Quiz, entity: Entity) {

    if (game.GAME_STATE == GameState.TITLE_SCREEN) {
        game.reset_index()
        game.GAME_STATE = GameState.TUTORIAL
    } else if (game.GAME_STATE == GameState.TUTORIAL) {
        val TUTORIAL_SCREENS = 3

        if (game.INDEX < TUTORIAL_SCREENS - 1) {
            game.INDEX++
        } else {
            game.GAME_STATE = GameState.DIALOGUE
            game.reset_index()
        }
    } else if (game.GAME_STATE == GameState.DIALOGUE) {
        game.GAME_STATE = GameState.ACTION
        game.reset_index()
    } else if (entity.PLAYER_STATE == PlayerState.ATTACK) {
        entity.attacked()
        entity.decrease_enemy()
        entity.reset_player_state()

        game.reset_index()
        game.GAME_STATE = GameState.ATTACK_DIALOGUE


    } else if (entity.PLAYER_STATE == PlayerState.ITEM) {
        // Get the index amounts
        val quantity = game.ITEMS[game.INDEX].quantity
        if (quantity > 0) {
            // use the item
            game.ITEMS[game.INDEX].quantity--;
            entity.increase_player(game.ITEMS[game.INDEX].heal_amount)
            entity.PLAYER_STATE = PlayerState.ITEM_SUCCESS

        } else {
            entity.PLAYER_STATE = PlayerState.ITEM_FAIL
        }

        game.reset_index()
        game.GAME_STATE = GameState.ITEM_DIALOGUE
    } else if (entity.PLAYER_STATE == PlayerState.RUN) {
        if (game.INDEX == 0) {
            entity.reset_enemy()
            entity.reset_player()
            game.GAME_STATE = GameState.TITLE_SCREEN

        } else {
            game.GAME_STATE = GameState.ACTION
            entity.reset_player_state()
        }
        game.reset_index()

    } else if (game.GAME_STATE == GameState.ACTION) {
        when (game.INDEX) {
            0 -> entity.PLAYER_STATE = PlayerState.ATTACK
            1 -> entity.PLAYER_STATE = PlayerState.ITEM
            2 -> entity.PLAYER_STATE = PlayerState.RUN
        }
        game.reset_index()
    } else if (game.GAME_STATE == GameState.TASK) {
        if (!quiz.check_solution()) {
            entity.decrease_player()
            entity.PLAYER_STATE = PlayerState.INCORRECT
        } else {
            entity.PLAYER_STATE = PlayerState.CORRECT
        }

        game.GAME_STATE = GameState.CORRECT_INCORRECT
    } else if (game.GAME_STATE == GameState.CORRECT_INCORRECT) {
        if (entity.enemey_is_defeated()) {
            game.GAME_STATE = GameState.DIALOGUE
        }

        if (entity.player_is_defeated()) {
            game.GAME_STATE = GameState.GAME_OVER

        } else {
            game.GAME_STATE = GameState.DIALOGUE

        }

        entity.reset_player_state()
    } else if (game.GAME_STATE == GameState.GAME_OVER) {
        entity.reset_player()
        entity.reset_enemy()

        game.reset_index()
        game.GAME_STATE = GameState.TITLE_SCREEN

    } else if (game.GAME_STATE == GameState.ATTACK_DIALOGUE || game.GAME_STATE == GameState.ITEM_DIALOGUE) {
        entity.reset_player_state()
        game.reset_index()
        game.GAME_STATE = GameState.TASK

    }

}

fun handler_b(game: GameManager, quiz: Quiz, entity: Entity) {
    // can only go back if the player is in action
    if (game.GAME_STATE == GameState.ACTION) {
        entity.reset_player_state()
        game.reset_index()
        game.GAME_STATE = GameState.ACTION
    }

}