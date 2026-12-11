package com.example.inventariotienda.ui.lista

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.inventariotienda.R
import com.example.inventariotienda.data.Prenda

/**
 * P-01 Lista (pantalla inicial): lista de prendas con casilla de vendida y papelera.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    viewModel: ListaViewModel,
    onNuevaPrenda: () -> Unit,
    onRanking: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // Id de la prenda que se quiere borrar; si no es null se muestra D-01.
    // rememberSaveable para que el diálogo siga abierto al girar el móvil.
    var idPrendaABorrar by rememberSaveable { mutableStateOf<Long?>(null) }
    val prendaABorrar = uiState.prendas.find { it.id == idPrendaABorrar }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    MenuLista(onRanking = onRanking)
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNuevaPrenda) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = stringResource(R.string.nueva_prenda)
                )
            }
        }
    ) { innerPadding ->
        if (!uiState.cargando && uiState.prendas.isEmpty()) {
            // Lista vacía
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(R.string.lista_vacia),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                // Margen inferior para que el botón + no tape la última fila
                contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(uiState.prendas, key = { it.id }) { prenda ->
                    FilaPrenda(
                        prenda = prenda,
                        onCambiarVendida = { viewModel.cambiarVendida(prenda) },
                        onBorrar = { idPrendaABorrar = prenda.id }
                    )
                }
            }
        }
    }

    // D-01: confirmación de borrado
    if (prendaABorrar != null) {
        DialogoBorrar(
            nombrePrenda = prendaABorrar.nombre,
            onConfirmar = {
                viewModel.borrar(prendaABorrar)
                idPrendaABorrar = null
            },
            onCancelar = { idPrendaABorrar = null }
        )
    }
}

/**
 * Menú de tres puntos de la barra superior.
 * "Ordenar por…" (fase 5) y "Exportar" (fase 6) aún no están implementados.
 */
@Composable
private fun MenuLista(onRanking: () -> Unit) {
    var expandido by remember { mutableStateOf(false) }

    IconButton(onClick = { expandido = true }) {
        Icon(
            imageVector = Icons.Filled.MoreVert,
            contentDescription = stringResource(R.string.mas_opciones)
        )
    }
    DropdownMenu(expanded = expandido, onDismissRequest = { expandido = false }) {
        DropdownMenuItem(
            text = { Text(stringResource(R.string.menu_ordenar)) },
            onClick = { expandido = false },
            enabled = false
        )
        DropdownMenuItem(
            text = { Text(stringResource(R.string.menu_ranking)) },
            onClick = {
                expandido = false
                onRanking()
            }
        )
        DropdownMenuItem(
            text = { Text(stringResource(R.string.menu_exportar)) },
            onClick = { expandido = false },
            enabled = false
        )
    }
}

/**
 * Fila de una prenda: casilla de vendida, nombre, marca y talla, precio de venta y papelera.
 */
@Composable
private fun FilaPrenda(
    prenda: Prenda,
    onCambiarVendida: () -> Unit,
    onBorrar: () -> Unit
) {
    val descripcionVendida = stringResource(R.string.marcar_vendida, prenda.nombre)

    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = prenda.vendida,
                onCheckedChange = { onCambiarVendida() },
                // Para el lector de pantalla: "Sudadera Nike vendida", marcada o no
                modifier = Modifier.semantics { contentDescription = descripcionVendida }
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = prenda.nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.marca_talla, prenda.marca, prenda.talla),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(
                text = stringResource(R.string.precio_euros, prenda.precioVenta),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )
            IconButton(onClick = onBorrar) {
                Icon(
                    imageVector = Icons.Filled.Delete,
                    contentDescription = stringResource(R.string.borrar_prenda, prenda.nombre)
                )
            }
        }
    }
}
