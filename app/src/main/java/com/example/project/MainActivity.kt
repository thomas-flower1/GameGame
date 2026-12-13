package com.example.project

import android.location.GnssAntennaInfo
import androidx.compose.ui.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project.ui.theme.ProjectTheme
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp


// GLOBAL SCOPE
enum class GameState {
    TUTORIAL,
    ACTION,
    DIALOGUE,
    ATTACK,
    ITEM,
    RUN,
    TASK
}

enum class PlayerState {
    DEFAULT,
    JUMP,
    FALL
}



object GameManager {
    // remember variables
    var INTERACT_INDEX by mutableIntStateOf(0)
    var GAME_STATE by mutableStateOf(GameState.TUTORIAL)
    var PREV_GAME_STATE by mutableStateOf(GameState.TUTORIAL) // for the back button, shouldnt need a stack
    var PLAYER_STATE by mutableStateOf (PlayerState.DEFAULT)
    var TUTORIAL_INDEX by mutableStateOf(0)

    var SOLUTION_LINE = 0
    var QUIZ_LENGTH = 1

    // window configurations
    var WINDOW_WIDTH = 0.dp
    var WINDOW_HEIGHT = 0.dp
    var TOP_PADDING = 0.dp



    // static variables
    val DIALOGUE_DELAY = 85L
    val FONT_SIZE = 24.sp
    // TODO if have time allow the user to select which items they want to use
    val ACTIONS =  mutableListOf("ATTACK", "ITEM", "RUN")
    val ATTACKS = mutableListOf("PEW", "OUTSMART", "HACK", "FWEHOFEWHOEF")
    val ITEMS = mutableListOf("APPLE", "ENERGY DRINK", "COOKIE MHM")

    // These need to initiazed from inside the composable
    var SCREEN_HEIGHT: Dp = 0.dp
    var SCREEN_WIDTH: Dp = 0.dp
}

object TaskManager {
    val ARROW_X_COORDS = List(5) { Animatable(300f) }
    var ARROW_WIDTH by mutableStateOf(0)
    var PLAYER_WIDTH by mutableStateOf(0)
    var PLAYER_X_COORD by mutableStateOf(50f)
    var COUNT = 0;

}

object ENEMY{
    var HEALTH by mutableStateOf(5)

}

object PLAYER {
    var HEALTH by mutableStateOf(3)
    val MAX_HEALTH = 3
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
    GameManager.SCREEN_WIDTH = configuration.screenWidthDp.dp
    GameManager.SCREEN_HEIGHT = configuration.screenHeightDp.dp
    GameManager.WINDOW_WIDTH = GameManager.SCREEN_WIDTH * 0.99f
    GameManager.WINDOW_HEIGHT = GameManager.SCREEN_HEIGHT * 0.4f
    GameManager.TOP_PADDING = GameManager.SCREEN_HEIGHT * 0.075f



    val context = LocalContext.current

    // DRAWING SPRITES AND BACKGROUND
    draw_window(GameManager)
    Dpad(GameManager)

    if((GameManager.GAME_STATE == GameState.TUTORIAL)) {
        tutorial(GameManager, context)

    } else {

    draw_health(GameManager, ENEMY.HEALTH, "enemy")
    draw_health(GameManager, PLAYER.HEALTH, "player")





    // Menu Options
    handle_horizontal_menus(GameManager, context)

    if(GameManager.GAME_STATE == GameState.TASK || GameManager.GAME_STATE == GameState.TUTORIAL) {
        handle_vertical_menus(GameManager, context)
    }










}}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectTheme {

    }
}

