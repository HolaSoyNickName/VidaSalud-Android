package com.vidasalud.app.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppointmentDao {
    // CREATE: Registrar una cita
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: AppointmentEntity)
    // READ: Consultar todas las citas
    @Query("SELECT * FROM appointments ORDER BY date ASC, time ASC")
    fun getAllAppointments(): Flow<List<AppointmentEntity>>
    // READ: Consultar una cita por ID
    @Query("SELECT * FROM appointments WHERE id = :id")
    suspend fun getAppointmentById(id: Int): AppointmentEntity?
    // UPDATE: Actualizar una cita
    @Update
    suspend fun updateAppointment(appointment: AppointmentEntity)
    // DELETE: Eliminar una cita
    @Delete
    suspend fun deleteAppointment(appointment: AppointmentEntity)
}
