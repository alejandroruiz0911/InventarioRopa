package com.example.inventariotienda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.inventariotienda.ui.navegacion.NavegacionApp
import com.example.inventariotienda.ui.theme.InventarioTiendaTheme

/**
 * Única actividad de la app: aplica el tema y arranca la navegación.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // Contenedor de dependencias creado en InventarioApplication
        val container = (application as InventarioApplication).container
        setContent {
            InventarioTiendaTheme {
                NavegacionApp(container = container)
            }
        }
    }
}
