package com.example.project.ui

import android.content.Context
import androidx.compose.foundation.Image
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.R
import com.example.project.data.Saving
import com.example.project.helper.readCsv
import com.example.project.helper.readRandom
import com.example.project.models.Entity
import com.example.project.models.GameManager
import com.example.project.models.PlayerState
import com.example.project.ui.theme.pixelOperator
import com.example.project.ui.theme.vt323
import kotlinx.coroutines.launch

/** Drawing the title screen */
@Composable
fun Title_Screen(game: GameManager) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Image(
            painter = painterResource(R.drawable.title),
            contentDescription = "Title Screen. Press A to continue",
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

/** Loading the whole tutorial text and printing depending on the current index*/
@Composable
fun Tutorial(game: GameManager, context: Context) {
    val tutorialText = remember { readCsv(context, "tutorial.csv") }
    val currentString = tutorialText
        .getOrElse(game.INDEX) { "" }
        .replace(",", "\n\n")

    Box(
        modifier = Modifier
            .padding(top = game.TOP_PADDING)
            .width(game.WINDOW_WIDTH)
            .height(game.WINDOW_HEIGHT),
    ) {
        Text(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(20.dp)
                .padding(top = 50.dp),
            text = currentString,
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

/** Writing the random quacks to the screen */
@Composable
fun Dialogue(game: GameManager, context: Context, filename: String, entity: Entity) {
    val text = remember { readRandom(context, filename) }
    val currentString = TypeText(text, game.DIALOGUE_DELAY)

    // Helper functions
    Duck(game)
    Health(game, entity)

    BorderedBox(game) {
        Text(
            modifier = Modifier
                .padding(10.dp),
            fontFamily = pixelOperator,
            fontSize = game.FONT_SIZE,
            text = currentString
        )
    }
}

/** For Displaying either ACTION, ATTACK, ITEM, RUN */
@Composable
fun Action(game: GameManager, entity: Entity) {

    // helper UI functions
    Duck(game)
    Health(game, entity)

    BorderedBox(game) {
        if (entity.PLAYER_STATE == PlayerState.ATTACK) {
            DrawAction(game, game.ATTACKS, game.INDEX)

        } else if (entity.PLAYER_STATE == PlayerState.ITEM) {
            // Additional work to display the quantities
            val itemStrings = mutableListOf<String>()

            for (item in game.ITEMS) {
                itemStrings.add("${item.name}x${item.quantity}")
            }

            DrawAction(game, itemStrings, game.INDEX)

        } else if (entity.PLAYER_STATE == PlayerState.RUN) {
            DrawAction(game, mutableListOf("Yes", "No"), game.INDEX)

        } else {
            // defualt the 3 Actions screen
            DrawAction(game, game.ACTIONS, game.INDEX)
        }
    }
}

/** Helper for writing dialogue to the screen */
@Composable
fun DisplayDialogue(game: GameManager, entity: Entity, text: String) {
    Duck(game)
    Health(game, entity)

    val currentString = TypeText(text, game.DIALOGUE_DELAY)

    BorderedBox(game) {
        Text(
            modifier = Modifier.padding(10.dp),
            fontFamily = pixelOperator,
            fontSize = game.FONT_SIZE,
            text = currentString
        )
    }
}

/** Dialogue based on if you get the answer correct or not */
@Composable
fun CorrectIncorrectDialogue(game: GameManager, entity: Entity) {
    val text =
        remember { if (entity.PLAYER_STATE == PlayerState.CORRECT) "HAPPY QUACK QUACKKK" else "UNHAPPY QUACK QUACKK QUACKK" }
    DisplayDialogue(game, entity, text)
}

/** Dialogue based on if you used an item correctly or not */
@Composable
fun ItemDialogue(game: GameManager, entity: Entity) {
    val text =
        remember { if (entity.PLAYER_STATE == PlayerState.ITEM_SUCCESS) "ITEM HEALED YOU!" else "NO ITEM LEFT!" }
    DisplayDialogue(game, entity, text)
}

/** Dialogue when you attack */
@Composable
fun AttackDialogue(game: GameManager, entity: Entity) {
    val text = remember { "QUACK OUCH QUACK" }
    DisplayDialogue(game, entity, text)

}

@Composable
private fun GameText(text: String, game: GameManager, size: TextUnit = game.FONT_SIZE) {
    Text(text, fontFamily = vt323, fontSize = size)
}

/** Single summary row for the game over screen */
@Composable
private fun ScoreRow(label: String, value: String, game: GameManager) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        GameText(label, game)
        GameText(value, game)
    }
}

/** The game over screen which details successful actions */
@Composable
fun GameOver(game: GameManager, entity: Entity) {
    // Attack = 1 point, enemy defeated = 20 points
    val attackPoints = entity.ATTACK_COUNT * 1
    val enemyPoints = entity.ENEMIES_DEFEATED * 20
    val total = attackPoints + enemyPoints


    var highScore by remember { mutableStateOf(0) }
    LaunchedEffect(Unit) {
        val saved = game.dao.get("highScore") ?: 0
        if (total > saved) {
            game.dao.save(Saving("highScore", total))
            highScore = total
        } else {
            highScore = saved

        }

    }




    Box(
        modifier = Modifier
            .padding(top = game.TOP_PADDING)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(0.8f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            GameText("GAME OVER", game, game.FONT_SIZE * 2)

            ScoreRow("ATTACKS x${entity.ATTACK_COUNT}", "${attackPoints}pts", game)
            ScoreRow("ENEMIES DEFEATED x${entity.ENEMIES_DEFEATED}", "${enemyPoints}pts", game)
            ScoreRow("TOTAL", "${total}pts", game)
            ScoreRow("HIGH SCORE", "${highScore}pts", game)
        }
    }
}

