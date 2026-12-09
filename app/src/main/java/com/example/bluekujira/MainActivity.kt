package com.example.bluekujira

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.bluekujira.ui.navigation.Screen
import com.example.bluekujira.ui.screens.DestinoDetailScreen
import com.example.bluekujira.ui.screens.HomeScreen
import com.example.bluekujira.ui.screens.LoginScreen
import com.example.bluekujira.ui.screens.RegistroScreen
import com.example.bluekujira.ui.screens.ReservacionScreen
import com.example.bluekujira.ui.theme.BlueKujiraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BlueKujiraTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        // 1. Login
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginClick = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onRegisterClick = {
                    navController.navigate(Screen.Registro.route)
                }
            )
        }

        // 2. Registro
        composable(Screen.Registro.route) {
            RegistroScreen(
                onRegistroSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onBackToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // 3. Home
        composable(Screen.Home.route) {
            HomeScreen(
                onDestinoClick = { destino ->
                    navController.navigate(Screen.DestinoDetail.createRoute(destino.idDestino))
                },
                onVerReservacionesClick = {}
            )
        }

        // 4. Detalle de Destino y Documentación
        composable(
            route = Screen.DestinoDetail.route,
            arguments = listOf(navArgument("destinoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val destinoId = backStackEntry.arguments?.getString("destinoId") ?: ""
            DestinoDetailScreen(
                destinoId = destinoId,
                onBackClick = { navController.popBackStack() },
                onReservarClick = {
                    navController.navigate(Screen.Reservacion.createRoute(destinoId))
                }
            )
        }

        // 5. Confirmar Reservación
        composable(
            route = Screen.Reservacion.route,
            arguments = listOf(navArgument("destinoId") { type = NavType.StringType })
        ) { backStackEntry ->
            val destinoId = backStackEntry.arguments?.getString("destinoId") ?: ""
            ReservacionScreen(
                destinoId = destinoId,
                onBackClick = { navController.popBackStack() },
                onConfirmarClick = {
                    // Acción al confirmar la reserva
                }
            )
        }
    }
}