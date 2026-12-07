package com.vidasalud.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.vidasalud.app.data.database.AppointmentEntity
import com.vidasalud.app.data.repository.AppointmentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class AppointmentViewModel(
    private val repository: AppointmentRepository
) : ViewModel() {

    val appointments = repository.getAllAppointments()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message.asStateFlow()

    // CREATE
    fun insertAppointment(appointment: AppointmentEntity) {
        viewModelScope.launch {
            try {
                repository.insertAppointment(appointment)
                _message.value = "Cita registrada correctamente."
            } catch (e: Exception) {
                _message.value = "No se pudo registrar la cita."
            }
        }
    }

    // UPDATE
    fun updateAppointment(appointment: AppointmentEntity) {
        viewModelScope.launch {
            try {
                repository.updateAppointment(appointment)
                _message.value = "Cita actualizada correctamente."
            } catch (e: Exception) {
                _message.value = "No se pudo actualizar la cita."
            }
        }
    }

    // DELETE
    fun deleteAppointment(appointment: AppointmentEntity) {
        viewModelScope.launch {
            try {
                repository.deleteAppointment(appointment)
                _message.value = "Cita eliminada correctamente."
            } catch (e: Exception) {
                _message.value = "No se pudo eliminar la cita."
            }
        }
    }

    // READ individual
    suspend fun getAppointmentById(id: Int): AppointmentEntity? {
        return repository.getAppointmentById(id)
    }

    fun clearMessage() {
        _message.value = null
    }
}
