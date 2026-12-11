package com.example.inventariotienda.data

/**
 * Listas cerradas de valores para los desplegables de tipo y talla.
 * Son datos que se guardan en la base de datos, no textos de la interfaz,
 * por eso están aquí y no en strings.xml.
 */
object Opciones {
    val TIPOS = listOf("Camiseta", "Camisa", "Sudadera", "Jersey", "Pantalón", "Chaqueta", "Otro")
    val TALLAS = listOf("XS", "S", "M", "L", "XL", "XXL", "Única")
}
