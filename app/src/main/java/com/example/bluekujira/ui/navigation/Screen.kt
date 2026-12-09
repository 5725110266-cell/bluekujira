package com.example.bluekujira.ui.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Registro : Screen("registro")
    object Home : Screen("home")
    object DestinoDetail : Screen("destino_detail/{destinoId}") {
        fun createRoute(destinoId: String) = "destino_detail/$destinoId"
    }
    object Reservacion : Screen("reservacion/{destinoId}") {
        fun createRoute(destinoId: String) = "reservacion/$destinoId"
    }
}