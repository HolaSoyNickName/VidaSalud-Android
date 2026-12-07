package com.vidasalud.app.data.repository

import com.vidasalud.app.data.database.AppointmentDao
import com.vidasalud.app.data.database.AppointmentEntity
import kotlinx.coroutines.flow.Flow

class AppointmentRepository(
    private val appointmentDao: AppointmentDao
) {

    // CREATE
    suspend fun insertAppointment(appointment: AppointmentEntity) {
        appointmentDao.insertAppointment(appointment)
    }

    // READ
    fun getAllAppointments(): Flow<List<AppointmentEntity>> {
        return appointmentDao.getAllAppointments()
    }

    suspend fun getAppointmentById(id: Int): AppointmentEntity? {
        return appointmentDao.getAppointmentById(id)
    }

    // UPDATE
    suspend fun updateAppointment(appointment: AppointmentEntity) {
        appointmentDao.updateAppointment(appointment)
    }

    // DELETE
    suspend fun deleteAppointment(appointment: AppointmentEntity) {
        appointmentDao.deleteAppointment(appointment)
    }
}
