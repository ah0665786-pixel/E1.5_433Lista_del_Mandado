package com.example.e15_433lista_del_mandado

data class Producto(
    val nombre: String,
    var seleccionado: Boolean = false,
    val categoria: String
)

object DatosRepositorio {
    val alimentos = listOf("Manzanas", "Plátanos", "Pan", "Arroz", "Frijoles", "Tomates")
    val lacteos = listOf("Leche", "Queso", "Yogur", "Mantequilla", "Crema")
    val limpieza = listOf("Detergente", "Jabón", "Cloro", "Esponjas", "Limpiador")
}