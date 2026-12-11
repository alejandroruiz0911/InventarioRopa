package com.example.inventariotienda.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Una prenda del inventario (tabla "prendas").
 * Cada prenda es única: no hay cantidades. Solo se modifica el campo [vendida].
 */
@Entity(tableName = "prendas")
data class Prenda(
    // Clave primaria autogenerada; 0 indica que Room debe asignarla al insertar
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    // De 1 a 40 caracteres
    val nombre: String,
    // Uno de los valores de Opciones.TIPOS
    val tipo: String,
    // De 1 a 30 caracteres
    val marca: String,
    // Uno de los valores de Opciones.TALLAS
    val talla: String,
    // De 0.01 a 9999.99
    val precioCompra: Double,
    // De 0.01 a 9999.99
    val precioVenta: Double,
    // Las prendas nuevas se guardan como no vendidas
    val vendida: Boolean = false
)
