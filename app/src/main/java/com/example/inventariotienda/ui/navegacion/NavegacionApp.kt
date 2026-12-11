package com.example.inventariotienda.ui.navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.inventariotienda.AppContainer
import com.example.inventariotienda.ui.lista.ListaViewModel
import com.example.inventariotienda.ui.lista.PantallaLista

// Rutas de las pantallas de la app
private object Rutas {
    const val LISTA = "lista"
    const val NUEVA = "nueva"
    const val RANKING = "ranking"
}

/**
 * Navegación de la app. P-01 Lista es la pantalla inicial.
 */
@Composable
fun NavegacionApp(container: AppContainer) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Rutas.LISTA
    ) {
        // P-01 Lista
        composable(Rutas.LISTA) {
            val viewModel: ListaViewModel = viewModel(
                factory = ListaViewModel.factory(
                    prendasRepositorio = container.prendasRepositorio
                )
            )
            PantallaLista(
                viewModel = viewModel,
                onNuevaPrenda = { navController.navigate(Rutas.NUEVA) },
                onRanking = { navController.navigate(Rutas.RANKING) }
            )
        }

        // P-02 Nueva prenda
        composable(Rutas.NUEVA) {
            // TODO fase 4: PantallaNuevaPrenda
        }

        // P-03 Ranking de ventas
        composable(Rutas.RANKING) {
            // TODO P-03 (a mano): RankingViewModel + PantallaRanking.
            // Atrás debe volver a P-01: navController.popBackStack()
        }
    }
}
