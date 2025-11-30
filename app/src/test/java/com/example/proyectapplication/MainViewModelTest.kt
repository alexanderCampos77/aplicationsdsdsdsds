package com.example.proyectapplication

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.proyectapplication.data.repository.AppRepository
import com.example.proyectapplication.models.Cliente
import com.example.proyectapplication.models.Producto
import com.example.proyectapplication.ui.viewmodel.MainViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any
import org.mockito.kotlin.never
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class MainViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var viewModel: MainViewModel

    @Mock
    private lateinit var repository: AppRepository

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
        viewModel = MainViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `obtenerProductos actualiza lista cuando es exitoso`() = runTest {
        val listaMock = listOf(Producto(1, "Test Cake", 100.0, "test_url", "Clásico", 10))

        whenever(repository.getProductos()).thenReturn(Result.success(listaMock))

        viewModel.loadProductos()

        assertEquals(listaMock, viewModel.productos.value)
    }

    @Test
    fun `guardarCliente con datos invalidos muestra error`() = runTest {
        viewModel.guardarCliente("", "", "")

        assertEquals("Error: Todos los campos deben estar llenos.", viewModel.mensajeUsuario.value)

        verify(repository, never()).guardarCliente(any())
    }

    @Test
    fun `guardarCliente exitoso actualiza estado cliente`() = runTest {
        val clienteGuardado = Cliente(1, "Juan", "juan@test.com", "978456324")
        val nombre = "Juan"

        whenever(repository.guardarCliente(any())).thenReturn(Result.success(clienteGuardado))

        viewModel.guardarCliente(nombre, clienteGuardado.email, clienteGuardado.telefono)

        assertEquals(clienteGuardado, viewModel.clienteActual.value)
        assertEquals("Cliente '$nombre' Creado con éxito.", viewModel.mensajeUsuario.value)
    }
}