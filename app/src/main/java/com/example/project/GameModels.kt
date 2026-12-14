package com.example.project

import android.content.Context
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.sp
import com.example.project.ui.theme.pixelOperator
import kotlin.random.Random
import kotlin.random.nextInt

enum class GameState { TUTORIAL, ACTION, DIALOGUE, ATTACK, ITEM, RUN, TASK}
enum class PlayerState { DEFAULT, JUMP, FALL }

class Quiz(val context: Context) {
    val COUNT = 2 // number of available files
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
        QUESTION= lines.dropLast(1)
        SOLUTION = lines.last().toInt() // the solution
        QUIZ_LENGTH = QUESTION.size

        }

    fun incease_index() {
        if(INDEX < QUIZ_LENGTH - 1) INDEX ++ else INDEX = 0
    }

    fun decrease_index() {
        if(INDEX == 0) INDEX = QUIZ_LENGTH - 1 else INDEX --

    }

    fun reset_index() {
        INDEX = 0
    }

    fun check_solution() : Boolean {
        return (SOLUTION - 1 == INDEX)

    }


    @Composable
    fun Draw(){
        val copy = QUESTION.toMutableList()
        copy[INDEX] = "> " + copy[INDEX]

        // Display to the screen
        Text(
            text = copy.joinToString("\n"),
            fontSize = 18.sp,
            fontFamily = pixelOperator
        )

    }

}

class Entity () {
    val PLAYER_MAX_HEALTH = 3
    val ENEMY_MAX_HEALTH = 5
    var ENEMY_HEALTH by mutableStateOf(ENEMY_MAX_HEALTH)
    var PLAYER_HEALTH by mutableStateOf(PLAYER_MAX_HEALTH)

    fun decrease_enemy() {
        ENEMY_HEALTH -= 1
    }

    fun reset_enemy() {
        ENEMY_HEALTH = ENEMY_MAX_HEALTH
    }

    fun decrease_player() {
        PLAYER_HEALTH -= 1
    }

    fun increase_player(){
        PLAYER_HEALTH += 1
    }


}
