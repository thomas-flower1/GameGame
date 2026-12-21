package com.example.project.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.project.R
import com.example.project.logic.handleDown
import com.example.project.logic.handleLeft
import com.example.project.logic.handleRight
import com.example.project.logic.handleUp
import com.example.project.logic.handlerA
import com.example.project.logic.handlerB
import com.example.project.models.Entity
import com.example.project.models.GameManager
import com.example.project.models.Quiz
import com.example.project.ui.theme.pixelOperator
import com.example.project.ui.theme.vt323
import kotlinx.coroutines.delay

/** Drawing the duck sprite */
@Composable
fun Duck(game: GameManager) {
    Image(
        painter = painterResource(R.drawable.duck),
        contentDescription = "A sprite of a duck.",
        modifier = Modifier
            .offset(game.WINDOW_WIDTH * 0.6f, game.WINDOW_HEIGHT * 0.2f)
            .size(
                width = 130.dp,
                height = 130.dp
            ),
        contentScale = ContentScale.FillBounds
    )
}

/** Drawing both the player and enemy health*/
@Composable
fun Health(game: GameManager, entity: Entity) {

    DrawHealth(game, "DUCK", game.WINDOW_WIDTH * 0.05f, game.TOP_PADDING, entity.ENEMY_HEALTH)
    DrawHealth(game, "PLAYER", game.WINDOW_WIDTH * 0.6f, game.TOP_PADDING * 3f, entity.PLAYER_HEALTH)
}

/** Draws a labelled health bar with an L-shaped border. */
@Composable
fun DrawHealth(game: GameManager, text: String, paddingX: Dp, paddingY: Dp, progress: Float) {
    Box(
        modifier = Modifier
            .width(game.WINDOW_WIDTH * 0.35f)
            .offset(x = paddingX, y = paddingY)
            .drawBehind {
                val stroke = 2.dp.toPx()

                // Left border (bottom half only)
                drawLine(Color.Black, Offset(0f, size.height / 2), Offset(0f, size.height), stroke)

                // Bottom border
                drawLine(Color.Black, Offset(0f, size.height), Offset(size.width, size.height), stroke)
            }
            .padding(12.dp)
    ) {
        Column {
            Text(text = text, fontFamily = vt323, fontSize = game.FONT_SIZE)

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = "HP: ", fontFamily = vt323, fontSize = game.FONT_SIZE)

                LinearProgressIndicator(
                    progress = { progress },
                    color = Color.Black,
                    trackColor = Color.White,
                    drawStopIndicator = {},
                    modifier = Modifier.border(1.dp, Color.Black)
                )
            }
        }
    }
}


/** Draws the box used for all dialogue options*/
@Composable
fun BorderedBox(game: GameManager, content: @Composable BoxScope.() -> Unit) {
    val shape = CutCornerShape(4.dp)

    // Outer box -  positions the panel on the screen
    Box(
        modifier = Modifier
            .padding(top = game.SCREEN_HEIGHT * 0.32f)
            .background(Color.White)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        // Double border
        Box(
            modifier = Modifier
                .width(game.SCREEN_WIDTH * 0.95f)
                .height(game.SCREEN_HEIGHT * 0.15f)
                .border(1.dp, Color.Black, shape)
                .padding(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .border(2.dp, Color.Black, shape)
                    .padding(2.dp),
                content = content
            )
        }
    }
}

/** Draws the actions grid*/
@Composable
fun DrawAction(game: GameManager, text: MutableList<String>, index: Int) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(1.dp)
    ) {
        // Drawing the options in a grid
        var currentIndex: Int = 0
        for (i in 0 until 2) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                for (j in 0 until 2) {
                    var currentText: String = try {
                        text[currentIndex]
                    } catch (e: IndexOutOfBoundsException) {
                        ""   // used if the index is invalid
                    }

                    if (index == currentIndex) {
                        currentText = "> $currentText"
                    }

                    Text(
                        text = currentText,
                        fontSize = game.FONT_SIZE,
                        fontFamily = pixelOperator,
                        modifier = Modifier.padding(start = 16.dp, top = 16.dp)
                    )
                    currentIndex += 1
                }
            }
        }
    }
}


/** Returns the new string every x amount of milliseconds */
@Composable
fun TypeText(text: String, delay: Long): String {
    var current by remember(text) { mutableStateOf("") }

    LaunchedEffect(text) {
        current = ""
        for (char in text) {
            current += char
            delay(delay)
        }
    }

    return current
}

/** Draws the border of the screen */
@Composable
fun DrawWindow(game: GameManager) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = game.TOP_PADDING),
        contentAlignment = Alignment.TopCenter

    ) {
        Box(
            modifier = Modifier
                .width(game.WINDOW_WIDTH)
                .height(game.WINDOW_HEIGHT)
                .border(1.dp, Color.Black)
                .background(Color.White)
        )

    }
}

/** Draws the white background */
@Composable
fun DrawBackground(game: GameManager) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        Box(
            modifier = Modifier
                .padding(top = game.TOP_PADDING + game.WINDOW_HEIGHT)
                .fillMaxSize()
                .background(Color(0xFFFFD93B))
        )
    }
}

/** A single button on the Dpad */
@Composable
private fun DpadButton(icon: ImageVector, description: String, onClick: () -> Unit) {
    Button(
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(0.dp),
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
    ) {
        Icon(imageVector = icon, contentDescription = description)
    }
}

/** An action button for either A or B */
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

/** Draws the Dpad buttons and Action Buttons */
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
                        handleUp(game, quiz, entity)
                    }
                }

                Row(modifier = Modifier.fillMaxWidth(0.5f)) {
                    DpadButton(Icons.AutoMirrored.Filled.KeyboardArrowLeft, "Move left") {
                        handleLeft(game, entity)
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    DpadButton(Icons.AutoMirrored.Filled.KeyboardArrowRight, "Move right") {
                        handleRight(game, entity)
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth(0.5f)
                ) {
                    DpadButton(Icons.Filled.KeyboardArrowDown, "Move down") {
                        handleDown(game, quiz, entity)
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
                    handlerA(game, quiz, entity)
                }
                ActionButton("B", Modifier.align(Alignment.BottomStart)) {
                    handlerB(game, entity)
                }
            }
        }
    }
}