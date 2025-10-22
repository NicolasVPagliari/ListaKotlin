package com.github.nicolasvpagliari.listas.repository

import androidx.compose.ui.graphics.Color
import com.github.nicolasvpagliari.listas.R
import com.github.nicolasvpagliari.listas.models.Publisher

val Asmodee = Publisher("Asmodee", R.drawable.asmodee, Color.White)
val Devir = Publisher("Devir", R.drawable.devir, Color(0xFF1E2349))
val PaperGames = Publisher("PaperGames", R.drawable.papergames, Color.White)

fun getAllPublishers(): List<Publisher> {
    return listOf(
        Asmodee,
        Devir,
        PaperGames
    )
}