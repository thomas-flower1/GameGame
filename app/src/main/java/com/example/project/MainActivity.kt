package com.example.project

import android.R.attr.progress
import androidx.compose.ui.graphics.Color
import android.os.Bundle
import android.view.Menu
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.currentRecomposeScope
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalProvider
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.ProjectTheme
import com.example.project.ui.theme.pixelOperator
import kotlinx.coroutines.delay
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp


// GLOBAL SCOPE
enum class GameState {
    ACTION,
    DIALOGUE,
    ATTACK,
    SPELL,
    ITEM,
    RUN
}

enum class Status {
    HEALTHY,
    STUN,
    ASLEEP,
    BURN,
    SCARED
}

object GameManager {
    // remember variables
    var INTERACT_INDEX by mutableIntStateOf(0)
    var GAME_STATE by mutableStateOf(GameState.ACTION)
    var PREV_GAME_STATE by mutableStateOf(GameState.ACTION) // for the back button, shouldnt need a stack

    // static variables
    val DIALOGUE_DELAY = 85L
    // TODO if have time allow the user to select which items they want to use
    val ACTION: List<String> = listOf("ATTACK", "SPELL", "ITEM", "RUN")
    val ATTACKS: List<String> = listOf("PEWPEW", "TACKLE", "STUN", "BARK")

    // These need to initiazed from inside the composable
    var SCREEN_HEIGHT: Dp = 0.dp
    var SCREEN_WIDTH: Dp = 0.dp
}

object ENEMY{
    var HEALTH by mutableStateOf(1f)
    var STATUS = Status.HEALTHY

}




fun reset_game_manager() {
    GameManager.INTERACT_INDEX = 0
    GameManager.GAME_STATE = GameState.ACTION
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


    val context = LocalContext.current

    // DRAWING SPRITES AND BACKGROUND
    draw_background(GameManager, context)
    draw_window(GameManager)
    draw_sprite(GameManager, context, "ascii.txt")

    // Menu Options




    Dpad(GameManager)



    var dialogue_visible by remember { mutableStateOf(true) }

    // CHOOSING AN ACTION
    if(GameManager.GAME_STATE == GameState.ACTION) {
        menu(GameManager, GameManager.ACTION, GameManager.INTERACT_INDEX, false)
    }

    // ATTACK OPTION
    if(GameManager.GAME_STATE == GameState.ATTACK) {
        menu(GameManager, GameManager.ATTACKS, GameManager.INTERACT_INDEX, false)
    }

    // ITEM OPTION

    





    // DIALOGUE
    if(GameManager.GAME_STATE == GameState.DIALOGUE) {
        // reading the text
        var current_dialogue = read_random(context, "enemy.txt")

        // printing the text character by character
        dialogue(GameManager, current_dialogue, GameManager.DIALOGUE_DELAY)

    }


    // ENEMY HEALTH
    // TODO only make this visible during the attack stage and during the animtation
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        LinearProgressIndicator(
            progress = { ENEMY.HEALTH },
            color = Color.Black,
            trackColor = Color.White,
            strokeCap = StrokeCap.Butt,      // square ends instead of rounded
            gapSize = 0.dp,                  // no gap between filled part and track
            drawStopIndicator = {},          // no dot at the end of the track
            modifier = Modifier
                .padding(top = GameManager.SCREEN_HEIGHT * 0.1f)
                .width(GameManager.SCREEN_WIDTH * 0.8f)
                .height(12.dp)
                .border(2.dp, Color.Black)
        )
    }



}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectTheme {

    }
}

