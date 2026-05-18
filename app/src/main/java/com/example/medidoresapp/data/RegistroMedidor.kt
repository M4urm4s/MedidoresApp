package com.example.medidoresapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Entidad que representa un registro de lectura de medidor.
 * Cada instancia es una fila en la tabla "registros".
 */
@Entity(tableName = "registros")
data class RegistroMedidor(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val tipoGasto: String,
    val valorMedidor: Double,
    val fecha: String
)