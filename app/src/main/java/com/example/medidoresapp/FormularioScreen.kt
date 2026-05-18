package com.example.medidoresapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

/**
 * Pantalla de formulario para ingresar un nuevo registro de medidor.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioScreen(
    onGuardar: (String, Double, String) -> Unit,
    onVolver: () -> Unit
) {
    val tipos = listOf(
        stringResource(R.string.tipo_agua),
        stringResource(R.string.tipo_luz),
        stringResource(R.string.tipo_gas)
    )

    var tipoSeleccionado by remember { mutableStateOf(tipos[0]) }
    var valorTexto by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var expandido by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.titulo_formulario)) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Selector de tipo de servicio
            ExposedDropdownMenuBox(
                expanded = expandido,
                onExpandedChange = { expandido = !expandido }
            ) {
                OutlinedTextField(
                    value = tipoSeleccionado,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text(stringResource(R.string.label_tipo)) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false }
                ) {
                    tipos.forEach { tipo ->
                        DropdownMenuItem(
                            text = { Text(tipo) },
                            onClick = {
                                tipoSeleccionado = tipo
                                expandido = false
                            }
                        )
                    }
                }
            }

            // Campo valor del medidor
            OutlinedTextField(
                value = valorTexto,
                onValueChange = { valorTexto = it },
                label = { Text(stringResource(R.string.label_valor)) },
                modifier = Modifier.fillMaxWidth()
            )

            // Campo fecha
            OutlinedTextField(
                value = fecha,
                onValueChange = { fecha = it },
                label = { Text(stringResource(R.string.label_fecha)) },
                placeholder = { Text("DD/MM/AAAA") },
                modifier = Modifier.fillMaxWidth()
            )

            // Botones
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedButton(
                    onClick = onVolver,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.btn_volver))
                }

                Button(
                    onClick = {
                        val valor = valorTexto.toDoubleOrNull() ?: 0.0
                        if (valor > 0 && fecha.isNotBlank()) {
                            onGuardar(tipoSeleccionado, valor, fecha)
                        }
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text(stringResource(R.string.btn_guardar))
                }
            }
        }
    }
}