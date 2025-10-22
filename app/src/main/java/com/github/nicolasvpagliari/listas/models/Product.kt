package com.github.nicolasvpagliari.listas.models

data class Product (
    val name: String,
    val publisher: List<Publisher>,
)