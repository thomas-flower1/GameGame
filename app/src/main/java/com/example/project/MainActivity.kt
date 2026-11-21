package com.example.project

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
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp


// GLOBAL SCOPE
enum class GameState {
    ACTION,
    DIALOGUE

}

object GameManager {
    // remember variables
    var INTERACT_INDEX by mutableIntStateOf(0)
    var GAME_STATE by mutableStateOf(GameState.ACTION)

    // static variables
    val DIALOGUE_DELAY = 85L
    val ACTION: List<String> = listOf("ATTACK", "SPELL", "ITEM", "RUN")




    // These need to initiazed from inside the composable
    var SCREEN_HEIGHT: Dp = 0.dp
    var SCREEN_WIDTH: Dp = 0.dp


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

    // Menu Options




    Dpad(GameManager)



    var dialogue_visible by remember { mutableStateOf(true) }

    menu(GameManager, GameManager.ACTION, GameManager.INTERACT_INDEX, false)





    // DIALOGUE
    if(GameManager.GAME_STATE == GameState.DIALOGUE) {
        // reading the text
        var current_dialogue = read_random(context, "enemy.txt")
        println(current_dialogue)

        // calc how long the text is visible on the screen
        LaunchedEffect(current_dialogue) {
            delay(GameManager.DIALOGUE_DELAY * current_dialogue.length + 1000L)
            dialogue_visible = false
        }


        // printing the text character by character
        dialogue(GameManager, current_dialogue, GameManager.DIALOGUE_DELAY)

    }




}





@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProjectTheme {

    }
}

