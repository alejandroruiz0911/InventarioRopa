package com.example.inventariotienda.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Base de datos Room de la app. Solo tiene la tabla de prendas.
 */
@Database(entities = [Prenda::class], version = 1, exportSchema = false)
abstract class InventarioDatabase : RoomDatabase() {

    abstract fun prendaDao(): PrendaDao

    companion object {
        // Única instancia de la base de datos (patrón singleton)
        @Volatile
        private var instancia: InventarioDatabase? = null

        // Devuelve la instancia; la crea la primera vez que se pide
        fun getDatabase(context: Context): InventarioDatabase {
            return instancia ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    InventarioDatabase::class.java,
                    "inventario_database"
                ).build().also { instancia = it }
            }
        }
    }
}
