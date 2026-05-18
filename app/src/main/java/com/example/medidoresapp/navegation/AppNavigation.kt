package com.example.medidoresapp.navegacion

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medidoresapp.FormularioScreen
import com.example.medidoresapp.ListadoScreen
import com.example.medidoresapp.viewmodel.MedidorViewModel

/**
 * Configuracion de navegacion entre pantallas usando Navigation Compose.
 */
@Composable
fun AppNavigation(viewModel: MedidorViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "listado") {
        composable("listado") {
            ListadoScreen(
                registros = viewModel.registros.value,
                onAgregar = { navController.navigate("formulario") },
                onEliminar = { registro -> viewModel.eliminarRegistro(registro) }
            )
        }
        composable("formulario") {
            FormularioScreen(
                onGuardar = { tipo, valor, fecha ->
                    viewModel.agregarRegistro(tipo, valor, fecha)
                    navController.popBackStack()
                },
                onVolver = { navController.popBackStack() }
            )
        }
    }
}