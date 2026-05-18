package com.example.medidoresapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

/**
 * Data Access Object que define las operaciones de base de datos.
 */
@Dao
interface RegistroDao {
    @Query("SELECT * FROM registros ORDER BY id DESC")
    suspend fun obtenerTodos(): List<RegistroMedidor>

    @Insert
    suspend fun insertar(registro: RegistroMedidor)

    @Delete
    suspend fun eliminar(registro: RegistroMedidor)

    @Query("DELETE FROM registros")
    suspend fun eliminarTodos()
}