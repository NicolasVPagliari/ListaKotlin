package com.github.nicolasvpagliari.listas.repository

import com.github.nicolasvpagliari.listas.models.Publisher

val Asmodee = Publisher("Asmodee")
val Devir = Publisher("Devir")
val PaperGames = Publisher("PaperGames")

fun getAllPublishers(): List<Publisher> {
    return listOf(
        Asmodee,
        Devir,
        PaperGames
    )
}