package com.example.inventariotienda.data

import kotlinx.coroutines.flow.Flow

/**
 * Punto de acceso a las prendas para los ViewModel.
 * Oculta el DAO para que la interfaz no dependa directamente de Room.
 */
class PrendasRepositorio(private val prendaDao: PrendaDao) {

    // Todas las prendas; se vuelve a emitir cada vez que cambia la tabla
    fun obtenerTodas(): Flow<List<Prenda>> = prendaDao.obtenerTodas()

    // Prendas no vendidas, para exportar el inventario
    suspend fun obtenerNoVendidas(): List<Prenda> = prendaDao.obtenerNoVendidas()

    suspend fun insertar(prenda: Prenda) = prendaDao.insertar(prenda)

    suspend fun actualizar(prenda: Prenda) = prendaDao.actualizar(prenda)

    suspend fun borrar(prenda: Prenda) = prendaDao.borrar(prenda)
}
