package com.example.inventariotienda

import android.app.Application

/**
 * Clase Application de la app (declarada con android:name en el manifest).
 * Crea el AppContainer al arrancar para que esté disponible en toda la app.
 */
class InventarioApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
