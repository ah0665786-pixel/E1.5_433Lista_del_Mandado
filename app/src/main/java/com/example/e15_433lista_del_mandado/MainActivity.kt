package com.example.e15_433lista_del_mandado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.e15_433lista_del_mandado.ui.theme.E15_433Lista_del_MandadoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            E15_433Lista_del_MandadoTheme {
                val navController = rememberNavController()

                
                var listaMaestra by remember {
                    mutableStateOf(
                        DatosRepositorio.alimentos.map { Producto(it, categoria = "Alimentos") } +
                                DatosRepositorio.lacteos.map { Producto(it, categoria = "Lácteos") } +
                                DatosRepositorio.limpieza.map { Producto(it, categoria = "Limpieza") }
                    )
                }

                NavHost(navController = navController, startDestination = "principal") {
                    composable("principal") {
                        PantallaPrincipal(
                            listaItems = listaMaestra,
                            onListaChange = { nuevaLista -> listaMaestra = nuevaLista },
                            onFiltrarClick = { navController.navigate("filtrada") }
                        )
                    }
                    composable("filtrada") {
                        PantallaFiltrada(
                            listaItems = listaMaestra,
                            onListaChange = { nuevaLista -> listaMaestra = nuevaLista },
                            onVolver = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}