package com.example.bluekujira.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bluekujira.data.model.Destino
import com.example.bluekujira.data.repository.MockRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onDestinoClick: (Destino) -> Unit,
    onVerReservacionesClick: () -> Unit
) {
    val destinos = MockRepository.getDestinos()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Blue Kujira - Destinos") },
                actions = {
                    TextButton(onClick = onVerReservacionesClick) {
                        Text("Mis Viajes")
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(destinos) { destino ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { onDestinoClick(destino) }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = destino.nombre,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = destino.ubicacion,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = destino.descripcion,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Desde \$${destino.precio} MXN",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}