package com.example.bluekujira.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bluekujira.data.repository.MockRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReservacionScreen(
    destinoId: String,
    onBackClick: () -> Unit,
    onConfirmarClick: () -> Unit
) {
    val destino = MockRepository.getDestinos().find { it.idDestino == destinoId }

    var fechaViaje by remember { mutableStateOf("15/12/2026") }
    var personasCount by remember { mutableIntStateOf(1) }
    var mensajeExito by remember { mutableStateOf(false) }

    val precioUnitario = destino?.precio ?: 0.0
    val total = precioUnitario * personasCount

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Confirmar Reservación") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text("< Volver")
                    }
                }
            )
        }
    ) { paddingValues ->
        if (destino != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                Text(
                    text = "Resumen de tu Viaje",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = destino.nombre,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(text = destino.ubicacion)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Precio por persona: $$precioUnitario MXN",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Selección de Fecha
                OutlinedTextField(
                    value = fechaViaje,
                    onValueChange = { fechaViaje = it },
                    label = { Text("Fecha de Salida (DD/MM/AAAA)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Selección de Cantidad de Personas
                Text(
                    text = "Número de Pasajeros:",
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Button(
                        onClick = { if (personasCount > 1) personasCount-- },
                        enabled = personasCount > 1
                    ) {
                        Text("-")
                    }

                    Text(
                        text = "$personasCount pasajero(s)",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Button(
                        onClick = { personasCount++ }
                    ) {
                        Text("+")
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                Divider()

                Spacer(modifier = Modifier.height(16.dp))

                // Total
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Total a pagar:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "$$total MXN",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                if (mensajeExito) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        )
                    ) {
                        Text(
                            text = "¡Reservación realizada con éxito! 🎉",
                            modifier = Modifier.padding(16.dp),
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Button(
                    onClick = {
                        mensajeExito = true
                        onConfirmarClick()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !mensajeExito
                ) {
                    Text(if (mensajeExito) "¡Reservado!" else "Confirmar Reservación")
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("No se seleccionó ningún destino.")
            }
        }
    }
}