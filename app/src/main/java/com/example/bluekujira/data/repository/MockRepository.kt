package com.example.bluekujira.data.repository

import com.example.bluekujira.data.model.Destino
import com.example.bluekujira.data.model.Paquete
import com.example.bluekujira.data.model.Reservacion

object MockRepository {

    fun getDestinos(): List<Destino> = listOf(
        Destino(
            idDestino = "D1",
            nombre = "Cancún",
            descripcion = "Playas de arena blanca y aguas turquesas en el Caribe mexicano.",
            ubicacion = "Quintana Roo, México",
            precio = 4500.0,
            imagen = ""
        ),
        Destino(
            idDestino = "D2",
            nombre = "Costa Rica",
            descripcion = "Aventura en bosques nubosos, volcanes y playas.",
            ubicacion = "Centroamérica",
            precio = 8200.0,
            imagen = ""
        )
    )

    fun getPaquetes(): List<Paquete> = listOf(
        Paquete(
            idPaquete = "P1",
            nombre = "Cancún Todo Incluido",
            descripcion = "5 días y 4 noches con hospedaje y vuelos incluidos.",
            precio = 12000.0,
            duracion = "5 Días",
            idDestino = "D1"
        ),
        Paquete(
            idPaquete = "P2",
            nombre = "Costa Rica Adventure",
            descripcion = "Recorrido por volcanes, tirolesa y naturaleza.",
            precio = 15500.0,
            duracion = "7 Días",
            idDestino = "D2"
        )
    )

    fun getReservaciones(): List<Reservacion> = listOf(
        Reservacion(
            idReservacion = "R1",
            idUsuario = "U1",
            idPaquete = "P2",
            fechaViaje = "15/11/2026",
            cantidadPersonas = 2,
            total = 31000.0,
            estado = "Confirmada"
        )
    )
}