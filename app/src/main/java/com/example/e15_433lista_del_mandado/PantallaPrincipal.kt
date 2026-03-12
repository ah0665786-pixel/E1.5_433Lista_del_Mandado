package com.example.e15_433lista_del_mandado

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class) // Necesario para el TextField
@Composable
fun PantallaPrincipal(
    listaItems: List<Producto>,
    onListaChange: (List<Producto>) -> Unit,
    onFiltrarClick: () -> Unit
) {
    var categoriaVisible by remember { mutableStateOf("Alimentos") }
    var mostrarDialogo by remember { mutableStateOf(false) }
    var nombreNuevoProducto by remember { mutableStateOf("") }

    val listaFiltradaPorCategoria = listaItems.filter { it.categoria == categoriaVisible }

    Scaffold(
        topBar = {
            // Barra superior con el título
            TopAppBar(
                title = { Text("Mi Lista de Mandado", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            // Barra inferior con los botones principales
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Botón para agregar
                    Button(
                        onClick = { mostrarDialogo = true },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )
                    ) {
                        Text("Agregar Producto")
                    }
                    // Botón para filtrar
                    Button(onClick = { onFiltrarClick() }) {
                        Text("Ver Seleccionados")
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding) // Padding automático del Scaffold
                .padding(horizontal = 16.dp) // Padding extra para los lados
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // --- BOTONES DE CATEGORÍAS con SegmentedButton ---
            SegmentedButton(
                categoriaActual = categoriaVisible,
                onCategoriaChange = { categoriaVisible = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // --- LISTA DE PRODUCTOS ---
            if (listaFiltradaPorCategoria.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("No hay productos en esta categoría.", color = Color.Gray)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre items
                ) {
                    items(listaFiltradaPorCategoria) { producto ->
                        ProductoItem(
                            producto = producto,
                            onCheckedChange = { isChecked ->
                                val nuevaLista = listaItems.map {
                                    if (it.nombre == producto.nombre) it.copy(seleccionado = isChecked) else it
                                }
                                onListaChange(nuevaLista)
                            }
                        )
                    }
                }
            }
        }
    }

    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = { Text("Agregar a '$categoriaVisible'") },
            text = {
                OutlinedTextField(
                    value = nombreNuevoProducto,
                    onValueChange = { nombreNuevoProducto = it },
                    label = { Text("Nombre del producto") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(onClick = {
                    if (nombreNuevoProducto.isNotBlank()) {
                        val nuevo = Producto(nombreNuevoProducto, categoria = categoriaVisible)
                        onListaChange(listaItems + nuevo)
                        nombreNuevoProducto = ""
                        mostrarDialogo = false
                    }
                }) { Text("Confirmar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogo = false }) { Text("Cancelar") }
            }
        )
    }
}

// Composable reutilizable para cada fila de la lista
@Composable
fun ProductoItem(producto: Producto, onCheckedChange: (Boolean) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = producto.nombre,
                modifier = Modifier.weight(1f), // Ocupa todo el espacio disponible
                fontSize = 16.sp
            )
            Checkbox(
                checked = producto.seleccionado,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

// Composable reutilizable para los botones de categoría
@Composable
fun SegmentedButton(categoriaActual: String, onCategoriaChange: (String) -> Unit) {
    val categorias = listOf("Alimentos", "Lácteos", "Limpieza")
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            categorias.forEach { categoria ->
                Button(
                    onClick = { onCategoriaChange(categoria) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (categoriaActual == categoria) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                        contentColor = if (categoriaActual == categoria) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(categoria)
                }
            }
        }
    }
}
