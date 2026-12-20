package com.example.project.helper

import android.content.Context
import kotlin.random.Random

fun readRandom(context: Context, filename: String): String {
    // Function that takes in a file, reads a random line and returns it
    // This is to randomly select enemy in kotlin

    val lines: List<String> = context.assets.open(filename)
        .bufferedReader()
        .use { it.readLines() }

    val random_index = Random.nextInt(lines.size)
    return lines[random_index]

}

fun readCsv(context: Context, filename: String): List<String> {
    return context.assets.open(filename).bufferedReader().use { it.readLines() }
}

fun readQuestions(context: Context, filename: String): List<String> {
    return context.assets.open(filename).bufferedReader().use {
        it.readText().split("---").map { chunk -> chunk.trim() }
    }
}



