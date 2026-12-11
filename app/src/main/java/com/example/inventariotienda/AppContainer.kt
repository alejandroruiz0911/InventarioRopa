package com.example.inventariotienda

import android.content.Context
import com.example.inventariotienda.data.InventarioDatabase
import com.example.inventariotienda.data.PrendasRepositorio

/**
 * Contenedor de dependencias de la app.
 * Crea una sola vez los repositorios y los comparte con todos los ViewModel.
 */
class AppContainer(context: Context) {

    // Repositorio de prendas sobre la base de datos Room.
    // by lazy: la base de datos no se abre hasta que alguien la necesita.
    val prendasRepositorio: PrendasRepositorio by lazy {
        PrendasRepositorio(InventarioDatabase.getDatabase(context).prendaDao())
    }
}
