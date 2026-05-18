package com.example.medidoresapp

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.medidoresapp.data.RegistroMedidor

/**
 * Pantalla principal que muestra la lista de registros de medidores.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListadoScreen(
    registros: List<RegistroMedidor>,
    onAgregar: () -> Unit,
    onEliminar: (RegistroMedidor) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.titulo_listado)) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Button(
                onClick = onAgregar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(stringResource(R.string.btn_agregar))
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (registros.isEmpty()) {
                Text(
                    text = stringResource(R.string.sin_registros),
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    style = MaterialTheme.typography.bodyLarge
                )
            } else {
                LazyColumn {
                    items(registros) { registro ->
                        RegistroItem(registro = registro, onEliminar = onEliminar)
                    }
                }
            }
        }
    }
}

/**
 * Composable que representa una fila individual en la lista.
 */
@Composable
fun RegistroItem(
    registro: RegistroMedidor,
    onEliminar: (RegistroMedidor) -> Unit
) {
    val icono = when (registro.tipoGasto) {
        "Agua", "Water" -> R.drawable.ic_agua
        "Luz", "Electricity" -> R.drawable.ic_luz
        "Gas" -> R.drawable.ic_gas
        else -> R.drawable.ic_agua
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = icono),
                contentDescription = registro.tipoGasto,
                modifier = Modifier.size(40.dp),
                tint = androidx.compose.ui.graphics.Color.Unspecified
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = registro.tipoGasto,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Valor: ${registro.valorMedidor}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = registro.fecha,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            IconButton(onClick = { onEliminar(registro) }) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar"
                )
            }
        }
    }
}