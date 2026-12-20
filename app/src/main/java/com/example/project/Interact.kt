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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

@Composable
private fun DpadButton(icon: ImageVector, description: String, onClick: () -> Unit) {
    Button(
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(0.dp),
        onClick = onClick ,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
    ) {
        Icon(imageVector = icon, contentDescription = description)
    }
}

@Composable
private fun ActionButton(label: String, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.size(48.dp),
        shape = CircleShape,
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
    ) {
        Text(label)
    }
}

@Composable
fun Dpad(game: GameManager, quiz: Quiz, entity: Entity) {
    Box(modifier = Modifier.fillMaxSize()) {

        // Positions the whole controller on the screen
        Box(modifier = Modifier.offset(game.SCREEN_WIDTH * 0.05f, game.SCREEN_HEIGHT * 0.6f)) {

            // Arrow buttons
            Column {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth(0.5f)
                ) {
                    DpadButton(Icons.Filled.KeyboardArrowUp, "Move up") {
                        handle_up(game, quiz, entity)
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(0.5f)) {
                    DpadButton(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Move left") {
                        handle_left(game, quiz, entity)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    DpadButton(Icons.AutoMirrored.Filled.KeyboardArrowRight, "Move right") {
                        handle_right(game, quiz, entity)
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth(0.5f)
                ) {
                    DpadButton(Icons.Filled.KeyboardArrowDown, "Move down") {
                        handle_down(game, quiz, entity)
                    }
                }
            }

            // A and B buttons
            Box(
                modifier = Modifier
                    .padding(start = game.SCREEN_WIDTH * 0.6f)
                    .size(width = 110.dp, height = 90.dp)
            ) {
                ActionButton("A", Modifier.align(Alignment.TopEnd)) {
                    handler_a(game, quiz, entity)
                }
                ActionButton("B", Modifier.align(Alignment.BottomStart)) {
                    handler_b(game, quiz, entity)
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
        quiz.new_quiz()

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