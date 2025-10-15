package com.github.nicolasvpagliari.listas.repository

import com.github.nicolasvpagliari.listas.models.Product

fun getAllProducts(): List<Product> {
    return listOf(
        Product("Azul", listOf(Asmodee)),
        Product("Tcket to Ride", listOf(Asmodee))
    )
}