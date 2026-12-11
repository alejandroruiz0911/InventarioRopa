package com.example.inventariotienda.ui.lista

import com.example.inventariotienda.data.Prenda

/**
 * Estado de la pantalla P-01 Lista.
 */
data class ListaUiState(
    // Prendas en el orden en que se muestran (de momento, más recientes primero)
    val prendas: List<Prenda> = emptyList(),
    // true hasta que llega la primera lista de Room; evita mostrar
    // "Todavía no hay prendas" durante un instante al abrir la app
    val cargando: Boolean = true
)
