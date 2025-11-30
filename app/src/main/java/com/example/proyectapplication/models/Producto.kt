package com.example.proyectapplication.models

data class Producto(
    val id: Int?,
    val nombre: String,
    val precio: Double,
    val imagen: String,
    val categoria: String,
    val stock: Int
){

    fun mostrarInfo(){
        println("Producto: $nombre, $precio, $id")
    }
}