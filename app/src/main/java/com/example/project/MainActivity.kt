package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project.ui.theme.ProjectTheme
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext


object TaskManager {
    val ARROW_X_COORDS = List(5) { Animatable(300f) }
    var ARROW_WIDTH by mutableStateOf(0)
    var PLAYER_WIDTH by mutableStateOf(0)
    var PLAYER_X_COORD by mutableStateOf(50f)
    var COUNT = 0;

}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectTheme {
                Game()

            }
        }
    }
}

// The main function keeping track of the game state and the current screen
@Composable
fun Game() {


    // INIT
    val configuration = LocalConfiguration.current
    val context = LocalContext.current


    // CREATING GAME OBJECTS
    val game = remember { GameManager(configuration.screenWidthDp.dp, configuration.screenHeightDp.dp) }
    val quiz = remember { Quiz(context) }
    val entity = remember { Entity() }

    // DRAWING SPRITES AND BACKGROUND
    game.draw_window()
    Dpad(game, quiz, entity)

    when(game.GAME_STATE) {
        GameState.TITLE_SCREEN -> Title_Screen(game)
        GameState.TUTORIAL -> Tutorial(game, context)
        GameState.ACTION -> Action(game, entity)
        GameState.DIALOGUE -> Dialogue(game, context, "duck.txt", entity)
        GameState.TASK -> quiz.Question(game, entity)
        GameState.CORRECT_INCORRECT -> Correct_Incorrect_Dialogue(game, entity)
        else -> return
    }







}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectTheme {

    }
}

