package com.github.nicolasvpagliari.listas.repository

import androidx.compose.ui.text.toLowerCase
import com.github.nicolasvpagliari.listas.models.Product
import com.github.nicolasvpagliari.listas.models.Publisher

fun getAllProducts(): List<Product> {
    return listOf(
        Product("Azul", listOf(Asmodee)),
        Product("Ticket to Ride", listOf(Asmodee))
    )
}

fun getProductBy(publisher: Publisher): List<Product> {
    return getAllProducts().filter {
        it.publisher.contains(publisher)
    }
}

fun getProductBy(product: String): List<Product> {
    return getAllProducts().filter {
        it.name.startsWith(prefix = product, ignoreCase = true)
    }
}