package com.example.bluekujira.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bluekujira.data.repository.MockRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DestinoDetailScreen(
    destinoId: String,
    onBackClick: () -> Unit,
    onReservarClick: () -> Unit
) {
    val destino = MockRepository.getDestinos().find { it.idDestino == destinoId }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(destino?.nombre ?: "Detalle del Destino") },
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
                    text = destino.nombre,
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = destino.ubicacion,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Descripción del Viaje",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = destino.descripcion,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(24.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = " Documentación Requerida",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("• Pasaporte vigente (mínimo 6 meses de validez).")
                        Text("• Identificación oficial (INE / Cédula).")
                        Text("• Comprobante de vacuna / Pase de salud (si aplica).")
                        Text("• Seguro de viajero con cobertura médica.")
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Precio estimado:",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "$${destino.precio} MXN",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = onReservarClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Reservar este Viaje")
                }
            }
        } else {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("No se encontró la información del destino.")
            }
        }
    }
}