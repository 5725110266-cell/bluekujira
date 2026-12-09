package com.example.bluekujira.data.model

data class Reservacion(
    val idReservacion: String = "",
    val idUsuario: String = "",
    val idPaquete: String = "",
    val fechaViaje: String = "",
    val cantidadPersonas: Int = 1,
    val total: Double = 0.0,
    val estado: String = "Pendiente"
)