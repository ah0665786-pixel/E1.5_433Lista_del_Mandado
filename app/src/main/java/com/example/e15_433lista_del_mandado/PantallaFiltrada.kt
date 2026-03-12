package com.example.e15_433lista_del_mandado

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaFiltrada(
    listaItems: List<Producto>, // Recibimos la lista maestra de MainActivity
    onListaChange: (List<Producto>) -> Unit, // Función para avisar que algo cambió
    onVolver: () -> Unit
) {
    // Filtramos para ver solo los que están marcados como "seleccionado = true"
    val productosSeleccionados = listaItems.filter { it.seleccionado }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Selección", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            if (productosSeleccionados.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No hay productos seleccionados.",
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                    )
                }
            } else {
                // Agrupamos por categoría para que se vea ordenado
                val agrupados = productosSeleccionados.groupBy { it.categoria }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    agrupados.forEach { (categoria, productosDeCategoria) ->
                        item {
                            Text(
                                text = categoria,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(top = 16.dp, bottom = 4.dp)
                            )
                        }

                        items(productosDeCategoria) { producto ->
                            // DISEÑO DE CADA PRODUCTO CON SU CHECKBOX
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 16.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = producto.seleccionado,
                                        onCheckedChange = { isChecked ->
                                            // Actualizamos la lista maestra global
                                            val nuevaLista = listaItems.map {
                                                if (it.nombre == producto.nombre) it.copy(seleccionado = isChecked) else it
                                            }
                                            onListaChange(nuevaLista)
                                        }
                                    )

                                    Spacer(modifier = Modifier.width(8.dp))

                                    Text(
                                        text = producto.nombre,
                                        fontSize = 17.sp,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}