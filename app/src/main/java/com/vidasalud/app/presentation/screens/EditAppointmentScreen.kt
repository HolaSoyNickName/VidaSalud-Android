package com.vidasalud.app.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vidasalud.app.data.database.AppointmentEntity
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import java.time.format.ResolverStyle

private val EditGreen = Color(0xFF2E7D32)
private val EditLightGreen = Color(0xFFE8F5E9)
private val EditBackground = Color(0xFFF5F8F5)
private val EditText = Color(0xFF26332A)
private val EditGray = Color(0xFF718078)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditAppointmentScreen(
    appointment: AppointmentEntity,
    onSave: (AppointmentEntity) -> Unit,
    onCancel: () -> Unit
) {
    var patientName by remember(appointment.id) {
        mutableStateOf(appointment.patientName)
    }
    var doctorName by remember(appointment.id) {
        mutableStateOf(appointment.doctorName)
    }
    var specialty by remember(appointment.id) {
        mutableStateOf(appointment.specialty)
    }
    var date by remember(appointment.id) {
        mutableStateOf(appointment.date)
    }
    var time by remember(appointment.id) {
        mutableStateOf(appointment.time)
    }
    var reason by remember(appointment.id) {
        mutableStateOf(appointment.reason)
    }
    var status by remember(appointment.id) {
        mutableStateOf(appointment.status)
    }

    var errorMessage by remember { mutableStateOf("") }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }

    val statuses = listOf(
        "Pendiente",
        "Confirmada",
        "Completada",
        "Cancelada"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(EditBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Surface(
            color = EditLightGreen,
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "VIDASALUD  •  CITAS MÉDICAS",
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp),
                color = EditGreen,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Editar cita",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = EditText
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Actualiza los datos de tu cita médica.",
            color = EditGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(26.dp))

        Text(
            text = "Información del paciente",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = EditGreen
        )

        Spacer(modifier = Modifier.height(14.dp))

        EditTextField(
            label = "Nombre del paciente",
            value = patientName,
            onValueChange = { patientName = it }
        )

        EditTextField(
            label = "Nombre del médico",
            value = doctorName,
            onValueChange = { doctorName = it }
        )

        EditTextField(
            label = "Especialidad médica",
            value = specialty,
            onValueChange = { specialty = it }
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Fecha y horario",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = EditGreen
        )

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = date,
            onValueChange = {},
            readOnly = true,
            label = { Text("Fecha de la cita") },
            trailingIcon = {
                Text(
                    text = "▦",
                    color = EditGreen,
                    fontSize = 23.sp,
                    modifier = Modifier.padding(end = 12.dp)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 13.dp),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = EditGreen,
                unfocusedBorderColor = Color(0xFFD7E3D8),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = EditText,
                unfocusedTextColor = EditText,
                focusedLabelColor = EditGreen,
                unfocusedLabelColor = EditGray
            )
        )

        OutlinedButton(
            onClick = { showDatePicker = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = EditGreen
            )
        ) {
            Text("Seleccionar fecha en calendario")
        }

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = time,
            onValueChange = {},
            readOnly = true,
            label = { Text("Hora de la cita") },
            trailingIcon = {
                Text(
                    text = "◷",
                    color = EditGreen,
                    fontSize = 25.sp,
                    modifier = Modifier.padding(end = 12.dp)
                )
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = EditGreen,
                unfocusedBorderColor = Color(0xFFD7E3D8),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = EditText,
                unfocusedTextColor = EditText,
                focusedLabelColor = EditGreen,
                unfocusedLabelColor = EditGray
            )
        )

        OutlinedButton(
            onClick = { showTimePicker = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = EditGreen
            )
        ) {
            Text("Seleccionar hora")
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Detalles de la consulta",
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            color = EditGreen
        )

        Spacer(modifier = Modifier.height(14.dp))

        EditTextField(
            label = "Motivo de consulta",
            value = reason,
            onValueChange = { reason = it },
            singleLine = false
        )

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "Estado de la cita",
            fontWeight = FontWeight.SemiBold,
            color = EditText,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = status,
                onValueChange = {},
                readOnly = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(
                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                    ),
                shape = RoundedCornerShape(14.dp),
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = EditGreen,
                    unfocusedBorderColor = Color(0xFFD7E3D8),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = EditText,
                    unfocusedTextColor = EditText
                )
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                statuses.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            status = option
                            expanded = false
                        }
                    )
                }
            }
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage,
                color = Color(0xFFD32F2F),
                fontSize = 13.sp
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        Button(
            onClick = {
                if (
                    patientName.isBlank() ||
                    doctorName.isBlank() ||
                    specialty.isBlank() ||
                    date.isBlank() ||
                    time.isBlank() ||
                    reason.isBlank()
                ) {
                    errorMessage = "Completa todos los campos obligatorios."
                } else {
                    onSave(
                        appointment.copy(
                            patientName = patientName.trim(),
                            doctorName = doctorName.trim(),
                            specialty = specialty.trim(),
                            date = date.trim(),
                            time = time.trim(),
                            reason = reason.trim(),
                            status = status
                        )
                    )
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = EditGreen
            )
        ) {
            Text(
                "Guardar cambios",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onCancel,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = EditGreen
            )
        ) {
            Text("Cancelar")
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

    if (showDatePicker) {
        val initialDate = remember(date) {
            parseEditDate(date)
        }

        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = initialDate
                .atStartOfDay(ZoneOffset.UTC)
                .toInstant()
                .toEpochMilli()
        )

        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            date = Instant.ofEpochMilli(millis)
                                .atZone(ZoneOffset.UTC)
                                .toLocalDate()
                                .format(
                                    DateTimeFormatter.ofPattern("dd/MM/uuuu")
                                )
                        }
                        showDatePicker = false
                    }
                ) {
                    Text("Aceptar", color = EditGreen)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePicker = false }
                ) {
                    Text("Cancelar", color = EditGray)
                }
            },
            colors = DatePickerDefaults.colors(
                containerColor = Color.White
            )
        ) {
            DatePicker(
                state = datePickerState,
                showModeToggle = false,
                colors = DatePickerDefaults.colors(
                    selectedDayContainerColor = EditGreen,
                    todayDateBorderColor = EditGreen,
                    todayContentColor = EditGreen
                )
            )
        }
    }

    if (showTimePicker) {
        val parts = time.split(":")
        val initialHour = parts.getOrNull(0)?.toIntOrNull() ?: 10
        val initialMinute = parts.getOrNull(1)?.toIntOrNull() ?: 0

        val timePickerState = rememberTimePickerState(
            initialHour = initialHour.coerceIn(0, 23),
            initialMinute = initialMinute.coerceIn(0, 59),
            is24Hour = true
        )

        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            title = {
                Text(
                    "Seleccionar hora",
                    fontWeight = FontWeight.Bold,
                    color = EditGreen
                )
            },
            text = {
                TimePicker(
                    state = timePickerState,
                    colors = TimePickerDefaults.colors(
                        selectorColor = EditGreen,
                        clockDialSelectedContentColor = Color.White,
                        clockDialUnselectedContentColor = EditText,
                        timeSelectorSelectedContainerColor = EditLightGreen,
                        timeSelectorUnselectedContainerColor = EditBackground
                    )
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        time = String.format(
                            "%02d:%02d",
                            timePickerState.hour,
                            timePickerState.minute
                        )
                        showTimePicker = false
                    }
                ) {
                    Text("Aceptar", color = EditGreen)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showTimePicker = false }
                ) {
                    Text("Cancelar", color = EditGray)
                }
            },
            containerColor = Color.White
        )
    }
}

@Composable
private fun EditTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 13.dp),
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3,
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = EditGreen,
            unfocusedBorderColor = Color(0xFFD7E3D8),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            focusedTextColor = EditText,
            unfocusedTextColor = EditText,
            focusedLabelColor = EditGreen,
            unfocusedLabelColor = EditGray,
            cursorColor = EditGreen
        )
    )
}

private fun parseEditDate(value: String): LocalDate {
    return try {
        val formatter = DateTimeFormatter
            .ofPattern("dd/MM/uuuu")
            .withResolverStyle(ResolverStyle.STRICT)

        LocalDate.parse(value, formatter)
    } catch (e: Exception) {
        LocalDate.now()
    }
}
