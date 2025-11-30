package com.example.proyectapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.proyectapplication.R
import com.example.proyectapplication.ui.viewmodel.MainViewModel
import coil.compose.AsyncImage


@Composable
fun HomeScreen(viewModel: MainViewModel, modifier: Modifier = Modifier) {
    val productos by viewModel.productos.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "🍰 Pastelería 1000 Sabores",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (productos.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().weight(1f), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(productos) { producto ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(
                                model = producto.imagen,
                                contentDescription = producto.nombre,
                                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                                modifier = Modifier
                                    .size(80.dp)
                                    .padding(end = 8.dp)
                            )

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = producto.nombre,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = "Categoría: ${producto.categoria}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    text = "Precio: $${producto.precio}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }

                            Button(onClick = {

                            }) {
                                Text("Añadir")
                            }
                        }
                    }
                }
            }
        }
    }
}