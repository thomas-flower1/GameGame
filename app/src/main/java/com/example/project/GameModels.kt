package com.example.project

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.pixelOperator
import kotlin.random.Random
import kotlin.random.nextInt

enum class GameState { TITLE_SCREEN, TUTORIAL, ACTION, ATTACK_DIALOGUE, ITEM_DIALOGUE, DIALOGUE, TASK, CORRECT_INCORRECT, GAME_OVER }
enum class PlayerState { DEFAULT, ATTACK, ITEM, RUN, CORRECT, INCORRECT, ITEM_SUCCESS, ITEM_FAIL }
enum class EnemyState { ALIVE, DEFEATED }

class Item(val name: String, var quantity: Int, val heal_amount: Float)

class GameManager(val SCREEN_WIDTH: Dp, val SCREEN_HEIGHT: Dp) {
    var INDEX by mutableIntStateOf(0)
    var GAME_STATE by mutableStateOf(GameState.TITLE_SCREEN)

    // window configurations
    var WINDOW_WIDTH = 0.dp
    var WINDOW_HEIGHT = 0.dp
    var TOP_PADDING = 0.dp

    val DIALOGUE_DELAY = 40L
    val FONT_SIZE = 24.sp
    val ACTIONS = mutableListOf("ATTACK", "ITEM", "RUN")
    val ATTACKS = mutableListOf("PEW", "PEW", "PEW", "PEW")
    val ITEMS = mutableListOf(
        Item("APPLE", 3, 0.1f),
        Item("BANANA", 1, 0.5f),
        Item("ORANGE", 2, 0.2f),
        Item("PEAR", 1, 1f),
    )


    var previous = GameState.TITLE_SCREEN


    init {
        WINDOW_WIDTH = SCREEN_WIDTH * 0.99f
        WINDOW_HEIGHT = SCREEN_HEIGHT * 0.4f
        TOP_PADDING = SCREEN_HEIGHT * 0.075f

    }


    fun reset_index() {
        INDEX = 0
    }

    @Composable
    fun draw_window() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = TOP_PADDING),
            contentAlignment = Alignment.TopCenter

        ) {
            Box(
                modifier = Modifier
                    .width(WINDOW_WIDTH)
                    .height(WINDOW_HEIGHT)
                    .border(1.dp, Color.Black)
                    .background(Color.White)
            )

        }
    }

    @Composable
    fun draw_background() {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
        ) {
            Box(
                modifier = Modifier
                    .padding(top = TOP_PADDING + WINDOW_HEIGHT)
                    .fillMaxSize()
                    .background(Color(0xFFFFD93B))
            )
        }
    }


}

class Quiz(val context: Context) {
    val COUNT = 10 // number of available files
    var SOLUTION = 0
    var QUIZ_LENGTH = 0
    var QUESTION by mutableStateOf(listOf<String>())
    var INDEX by mutableStateOf(0)
        private set

    init {
        // on creation generate a quiz
        new_quiz()
    }

    fun new_quiz() {
        // function that populates formats the string and assigns the solution
        INDEX = 0
        val filename = "quiz" + Random.nextInt(1..COUNT) + ".txt"

        // reading the file
        val lines: List<String> = context.assets.open(filename)
            .bufferedReader()
            .use { it.readLines() }

        // working with the strings
        QUESTION = lines.dropLast(1)
        SOLUTION = lines.last().toInt() // the solution
        QUIZ_LENGTH = QUESTION.size

    }

    fun incease_index() {
        if (INDEX < QUIZ_LENGTH - 1) INDEX++ else INDEX = 0
    }

    fun decrease_index() {
        if (INDEX == 0) INDEX = QUIZ_LENGTH - 1 else INDEX--

    }

    fun reset_index() {
        INDEX = 0
    }

    fun check_solution(): Boolean {
        return (SOLUTION - 1 == INDEX)

    }


    @Composable
    fun Draw() {
        val copy = QUESTION.toMutableList()
        copy[INDEX] = "> " + copy[INDEX]

        // Display to the screen
        Text(
            text = copy.joinToString("\n"),
            fontSize = 18.sp,
            fontFamily = pixelOperator
        )

    }

    @Composable
    fun Question(game: GameManager, entity: Entity) {
        new_quiz()
        Duck(game)

        Box(
            modifier = Modifier
                .padding(top = game.SCREEN_HEIGHT * 0.32f)
                .background(Color.White)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Bordered_Box(game) {
            }
        }

        Box(
            modifier = Modifier
                .padding(top = game.TOP_PADDING)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .border(1.dp, Color.Black, CutCornerShape(4.dp))
                    .background(Color.White)
                    .width(game.SCREEN_WIDTH * 0.65f)
                    .height((game.SCREEN_HEIGHT * 0.35f))
                    .padding(2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .border(2.dp, Color.Black, CutCornerShape(4.dp))
                        .width(game.SCREEN_WIDTH * 0.7f)
                        .height((game.SCREEN_HEIGHT * 0.35f))
                        .padding(2.dp),


                    ) {
                    Draw()

                }

            }

        }
    }
}


class Entity() {
    var ENEMY_HEALTH by mutableStateOf(1f)
        private set
    var PLAYER_HEALTH by mutableStateOf(1f)
        private set
    var PLAYER_STATE by mutableStateOf(PlayerState.DEFAULT)
    var ENEMY_STATE by mutableStateOf(EnemyState.ALIVE)
        private set
    var ENEMIES_DEFEATED by mutableStateOf(0)
        private set
    var ATTACK_COUNT by mutableStateOf(0)
        private set


    // ENEMY FUNCTIONS
    fun decrease_enemy() {
        ENEMY_HEALTH -= 0.1f
    }


    fun enemey_is_defeated(): Boolean {
        if (ENEMY_HEALTH <= 0) {
            ENEMIES_DEFEATED++
            ENEMY_HEALTH = 1F
            return true
        }
        return false

    }

    fun reset_enemy() {
        ENEMY_HEALTH = 1f
    }

    // PLAYER FUNCTIONS
    fun increase_player(amount: Float) {
        PLAYER_HEALTH = if (PLAYER_HEALTH + amount <= 1f) PLAYER_HEALTH + amount else 1f
    }

    fun decrease_player() {
        PLAYER_HEALTH -= 0.2f
    }

    fun reset_player() {
        PLAYER_HEALTH = 1f
        reset_player_state()

        // since this happens in game over too
        ATTACK_COUNT = 0
        ENEMIES_DEFEATED = 0
    }

    fun reset_player_state() {
        PLAYER_STATE = PlayerState.DEFAULT
    }

    fun player_is_defeated(): Boolean {
        return PLAYER_HEALTH <= 0f
    }

    fun attacked() {
        ATTACK_COUNT++
    }


}
