package com.vidasalud.app.data.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "appointments")
data class AppointmentEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val patientName: String,
    val doctorName: String,
    val specialty: String,
    val date: String,
    val time: String,
    val reason: String,
    val status: String = "Pendiente"
)
