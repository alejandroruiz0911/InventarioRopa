package com.example.inventariotienda.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * Acceso a la tabla "prendas".
 * Las lecturas que observa la interfaz devuelven Flow; las escrituras son suspend.
 */
@Dao
interface PrendaDao {

    // Todas las prendas, de la más reciente a la más antigua.
    // El orden elegido por el usuario (RF-05) se aplica después en el ViewModel.
    @Query("SELECT * FROM prendas ORDER BY id DESC")
    fun obtenerTodas(): Flow<List<Prenda>>

    // Prendas no vendidas, para exportarlas al CSV (RF-06)
    @Query("SELECT * FROM prendas WHERE vendida = 0 ORDER BY id DESC")
    suspend fun obtenerNoVendidas(): List<Prenda>

    // Añade una prenda nueva (RF-01)
    @Insert
    suspend fun insertar(prenda: Prenda)

    // Guarda los cambios de una prenda; se usa para marcar o desmarcar como vendida (RF-03)
    @Update
    suspend fun actualizar(prenda: Prenda)

    // Borra una prenda (RF-04)
    @Delete
    suspend fun borrar(prenda: Prenda)
}
