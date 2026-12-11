package com.example.inventariotienda.ui.lista

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.inventariotienda.data.Prenda
import com.example.inventariotienda.data.PrendasRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel de P-01 Lista: muestra las prendas, las marca como vendidas y las borra.
 */
class ListaViewModel(
    private val prendasRepositorio: PrendasRepositorio
) : ViewModel() {

    private val _uiState = MutableStateFlow(ListaUiState())
    val uiState: StateFlow<ListaUiState> = _uiState.asStateFlow()

    init {
        // Cada cambio en la tabla de prendas actualiza el estado de la pantalla
        viewModelScope.launch {
            prendasRepositorio.obtenerTodas().collect { prendas ->
                _uiState.update { it.copy(prendas = prendas, cargando = false) }
            }
        }
    }

    // Marca la prenda como vendida si no lo estaba, o la desmarca si lo estaba (RF-03)
    fun cambiarVendida(prenda: Prenda) {
        viewModelScope.launch {
            prendasRepositorio.actualizar(prenda.copy(vendida = !prenda.vendida))
        }
    }

    // Borra la prenda; la confirmación (D-01) ya se ha pedido en la pantalla (RF-04)
    fun borrar(prenda: Prenda) {
        viewModelScope.launch {
            prendasRepositorio.borrar(prenda)
        }
    }

    companion object {
        fun factory(
            prendasRepositorio: PrendasRepositorio
        ): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                ListaViewModel(prendasRepositorio)
            }
        }
    }
}
