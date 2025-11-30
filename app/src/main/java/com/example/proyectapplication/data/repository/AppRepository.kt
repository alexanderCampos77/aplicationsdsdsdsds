package com.example.proyectapplication.data.repository

import com.example.proyectapplication.data.network.ApiService
import com.example.proyectapplication.models.Cliente
import com.example.proyectapplication.models.Producto

class AppRepository(private val apiService: ApiService?) {
    suspend fun getProductos(): Result<List<Producto>> {
        return try {
            if (apiService != null) {
                val response = apiService.obtenerProductos()
                if (response.isSuccessful) {
                    Result.success(response.body() ?: emptyList())
                } else {
                    Result.failure(Exception("Error en el servidor (${response.code()}): ${response.message()}"))
                }
            } else {
                Result.failure(Exception("API Service no configurado."))
            }
        } catch (e: Exception) {
            Result.failure(Exception("Error de red: ${e.message}"))
        }
    }

    suspend fun guardarCliente(cliente: Cliente): Result<Cliente> {
        return try {
            if (apiService == null) return Result.failure(Exception("API Service no configurado."))

            val response = apiService.crearCliente(cliente)

            if (response.isSuccessful) {
                Result.success(response.body() ?: throw Exception("Respuesta de cliente vacía."))
            } else {
                Result.failure(Exception("Error al guardar cliente: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun buscarCliente(email: String): Result<Cliente> {
        return try {
            if (apiService == null) return Result.failure(Exception("API Service no configurado."))

            val response = apiService.obtenerCliente(email)

            if (response.isSuccessful) {
                val cliente = response.body()
                if (cliente != null) {
                    Result.success(cliente)
                } else {
                    Result.failure(Exception("Cliente no encontrado en la base de datos."))
                }
            } else {
                Result.failure(Exception("Error de búsqueda (${response.code()})."))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}