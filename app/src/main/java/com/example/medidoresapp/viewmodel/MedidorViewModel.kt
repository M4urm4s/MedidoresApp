package com.example.medidoresapp.viewmodel

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.medidoresapp.data.AppDatabase
import com.example.medidoresapp.data.RegistroMedidor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel que gestiona el estado de la aplicacion
 * y las operaciones de base de datos mediante corrutinas.
 */
class MedidorViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).registroDao()

    private val _registros = mutableStateOf<List<RegistroMedidor>>(emptyList())
    val registros: State<List<RegistroMedidor>> = _registros

    init {
        cargarRegistros()
    }

    /**
     * Carga todos los registros desde la base de datos.
     * Usa Dispatchers.IO para no bloquear el hilo principal.
     */
    private fun cargarRegistros() {
        viewModelScope.launch {
            val lista = withContext(Dispatchers.IO) {
                dao.obtenerTodos()
            }
            _registros.value = lista
        }
    }

    /**
     * Inserta un nuevo registro y recarga la lista.
     */
    fun agregarRegistro(tipoGasto: String, valorMedidor: Double, fecha: String) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                dao.insertar(
                    RegistroMedidor(
                        tipoGasto = tipoGasto,
                        valorMedidor = valorMedidor,
                        fecha = fecha
                    )
                )
            }
            cargarRegistros()
        }
    }

    /**
     * Elimina un registro especifico y recarga la lista.
     */
    fun eliminarRegistro(registro: RegistroMedidor) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                dao.eliminar(registro)
            }
            cargarRegistros()
        }
    }
}