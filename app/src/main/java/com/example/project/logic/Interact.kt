package com.example.project.logic

import com.example.project.models.Entity
import com.example.project.models.GameManager
import com.example.project.models.GameState
import com.example.project.models.PlayerState
import com.example.project.models.Quiz


fun handleLeft(game: GameManager, entity: Entity) {
    // CHECK PLAYER STATE FIRST SINCE THE "ATTACK" AND "ITEM" ARE IN TEH ACTION GAME STATE
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        // this can only be between 0 and 3 for the index
        game.INDEX = if (game.INDEX <= 0) game.ATTACKS.size - 1 else game.INDEX - 1
    } else if (entity.PLAYER_STATE == PlayerState.RUN) {
        // this can only be a 0 or a 1 - reflected here
        game.INDEX = if (game.INDEX == 0) 1 else 0
    } else if (game.GAME_STATE == GameState.ACTION) {
        // this can only be between 0 and 2 for the index
        game.INDEX = if (game.INDEX <= 0) game.ACTIONS.size - 1 else game.INDEX - 1
    }

}

fun handleRight(game: GameManager, entity: Entity) {
    // CHECK PLAYER STATE FIRST SINCE THE "ATTACK" AND "ITEM" ARE IN TEH ACTION GAME STATE
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        // this can only be between 0 and 3 for the index
        game.INDEX = if (game.INDEX >= game.ATTACKS.size - 1) 0 else game.INDEX + 1
    } else if (entity.PLAYER_STATE == PlayerState.RUN) {
        // this can only be a 0 or a 1 - reflected here
        game.INDEX = if (game.INDEX == 0) 1 else 0
    } else if (game.GAME_STATE == GameState.ACTION) {
        // this can only be between 0 and 2 for the index
        game.INDEX = if (game.INDEX == game.ACTIONS.size - 1) 0 else game.INDEX + 1
    }
}

fun handleUp(game: GameManager, quiz: Quiz, entity: Entity) {
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        // HARDCODED FOR A 4 MENU
        game.INDEX = if (game.INDEX == 0 || game.INDEX == 1) game.INDEX + 2 else game.INDEX - 2
    } else if (game.GAME_STATE == GameState.ACTION) {
        // HARDCODED FOR THE 3 MENU
        game.INDEX = if (game.INDEX == 0) 2 else 0
    } else if (game.GAME_STATE == GameState.TASK) {
        quiz.decreaseIndex()
    }

}

fun handleDown(game: GameManager, quiz: Quiz, entity: Entity) {
    if (entity.PLAYER_STATE == PlayerState.ATTACK || entity.PLAYER_STATE == PlayerState.ITEM) {
        // HARDCODED FOR A 4 MENU
        game.INDEX = if (game.INDEX == 0 || game.INDEX == 1) game.INDEX + 2 else game.INDEX - 2
    } else if (game.GAME_STATE == GameState.ACTION) {
        // HARDCODED FOR THE 3 MENU
        game.INDEX = if (game.INDEX == 0) 2 else 0
    } else if (game.GAME_STATE == GameState.TASK) {
        quiz.increaseIndex()
    }
}

fun handlerA(game: GameManager, quiz: Quiz, entity: Entity) {

    if (game.GAME_STATE == GameState.TITLE_SCREEN) {
        game.resetIndex()
        game.GAME_STATE = GameState.TUTORIAL
    } else if (game.GAME_STATE == GameState.TUTORIAL) {
        val TUTORIAL_SCREENS = 3

        if (game.INDEX < TUTORIAL_SCREENS - 1) {
            game.INDEX++
        } else {
            game.GAME_STATE = GameState.DIALOGUE
            game.resetIndex()
        }
    } else if (game.GAME_STATE == GameState.DIALOGUE) {
        game.GAME_STATE = GameState.ACTION
        game.resetIndex()
    } else if (entity.PLAYER_STATE == PlayerState.ATTACK) {
        entity.attacked()
        entity.decreaseEnemy()
        entity.resetPlayerState()

        game.resetIndex()
        game.GAME_STATE = GameState.ATTACK_DIALOGUE


    } else if (entity.PLAYER_STATE == PlayerState.ITEM) {
        // Get the index amounts
        val quantity = game.ITEMS[game.INDEX].quantity
        if (quantity > 0) {
            // use the item
            game.ITEMS[game.INDEX].quantity--;
            entity.increasePlayer(game.ITEMS[game.INDEX].heal_amount)
            entity.PLAYER_STATE = PlayerState.ITEM_SUCCESS

        } else {
            entity.PLAYER_STATE = PlayerState.ITEM_FAIL
        }

        game.resetIndex()
        game.GAME_STATE = GameState.ITEM_DIALOGUE
    } else if (entity.PLAYER_STATE == PlayerState.RUN) {
        if (game.INDEX == 0) {
            entity.resetEnemy()
            entity.resetPlayer()
            game.GAME_STATE = GameState.TITLE_SCREEN

        } else {
            game.GAME_STATE = GameState.ACTION
            entity.resetPlayerState()
        }
        game.resetIndex()

    } else if (game.GAME_STATE == GameState.ACTION) {
        when (game.INDEX) {
            0 -> entity.PLAYER_STATE = PlayerState.ATTACK
            1 -> entity.PLAYER_STATE = PlayerState.ITEM
            2 -> entity.PLAYER_STATE = PlayerState.RUN
        }
        game.resetIndex()
    } else if (game.GAME_STATE == GameState.TASK) {
        if (!quiz.checkSolution()) {
            entity.decreasePlayer()
            entity.PLAYER_STATE = PlayerState.INCORRECT
        } else {
            entity.PLAYER_STATE = PlayerState.CORRECT
        }

        game.GAME_STATE = GameState.CORRECT_INCORRECT
    } else if (game.GAME_STATE == GameState.CORRECT_INCORRECT) {
        if (entity.enemyIsDefeated()) {
            game.GAME_STATE = GameState.DIALOGUE
        }

        if (entity.playerIsDefeated()) {
            game.GAME_STATE = GameState.GAME_OVER

        } else {
            game.GAME_STATE = GameState.DIALOGUE

        }
        quiz.resetIndex()

        entity.resetPlayerState()
    } else if (game.GAME_STATE == GameState.GAME_OVER) {
        entity.resetPlayer()
        entity.resetEnemy()

        game.resetIndex()
        game.GAME_STATE = GameState.TITLE_SCREEN

    } else if (game.GAME_STATE == GameState.ATTACK_DIALOGUE || game.GAME_STATE == GameState.ITEM_DIALOGUE) {
        entity.resetPlayerState()
        game.resetIndex()
        game.GAME_STATE = GameState.TASK
        quiz.newQuiz()

    }

}

fun handlerB(game: GameManager, entity: Entity) {
    // can only go back if the player is in action
    if (game.GAME_STATE == GameState.ACTION) {
        entity.resetPlayerState()
        game.resetIndex()
        game.GAME_STATE = GameState.ACTION
    }

}