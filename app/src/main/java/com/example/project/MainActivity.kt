package com.example.project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp
import com.example.project.ui.theme.ProjectTheme
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import com.example.project.models.Entity
import com.example.project.models.GameManager
import com.example.project.models.GameState
import com.example.project.models.Quiz
import com.example.project.ui.Action
import com.example.project.ui.AttackDialogue
import com.example.project.ui.CorrectIncorrectDialogue
import com.example.project.ui.Dialogue
import com.example.project.ui.Dpad
import com.example.project.ui.DrawBackground
import com.example.project.ui.DrawWindow
import com.example.project.ui.GameOver
import com.example.project.ui.ItemDialogue
import com.example.project.ui.Title_Screen
import com.example.project.ui.Tutorial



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

@Composable
fun Game() {

    // INIT
    val configuration = LocalConfiguration.current
    val context = LocalContext.current

    // CREATING GAME OBJECTS
    val game =
        remember { GameManager(configuration.screenWidthDp.dp, configuration.screenHeightDp.dp, context) }
    val quiz = remember { Quiz(context) }
    val entity = remember { Entity() }

    // DRAWING SPRITES AND BACKGROUND
    DrawBackground(game)
    DrawWindow(game)
    Dpad(game, quiz, entity)

    when (game.GAME_STATE) {
        GameState.TITLE_SCREEN -> Title_Screen(game)
        GameState.TUTORIAL -> Tutorial(game, context)
        GameState.ACTION -> Action(game, entity)
        GameState.DIALOGUE -> Dialogue(game, context, "duck.txt", entity)
        GameState.TASK -> quiz.Question(game)
        GameState.CORRECT_INCORRECT -> CorrectIncorrectDialogue(game, entity)
        GameState.GAME_OVER -> GameOver(game, entity)
        GameState.ITEM_DIALOGUE -> ItemDialogue(game, entity)
        GameState.ATTACK_DIALOGUE -> AttackDialogue(game, entity)
    }
}
