
package com.vidasalud.app.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vidasalud.app.data.database.AppointmentEntity
import java.time.Instant
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter

private val FormGreen = Color(0xFF2E7D32)
private val FormLightGreen = Color(0xFFE8F5E9)
private val FormBackground = Color(0xFFF5F8F5)
private val FormText = Color(0xFF26332A)
private val FormGray = Color(0xFF718078)
private val FormBorder = Color(0xFFD7E3D8)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddAppointmentScreen(
    onSave: (AppointmentEntity) -> Unit,
    onCancel: () -> Unit
) {
    var patientName by remember { mutableStateOf("") }
    var doctorName by remember { mutableStateOf("") }
    var specialty by remember { mutableStateOf("") }
    var date by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }
    var specialtyExpanded by remember { mutableStateOf(false) }

    val specialties = listOf(
        "Medicina general",
        "Medicina interna",
        "Pediatría",
        "Ginecología y obstetricia",
        "Cardiología",
        "Dermatología",
        "Oftalmología",
        "Traumatología y ortopedia",
        "Neurología",
        "Psiquiatría",
        "Odontología",
        "Nutrición",
        "Urología",
        "Endocrinología",
        "Otra especialidad"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FormBackground)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Surface(
            color = FormLightGreen,
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "VIDASALUD  •  CITAS MÉDICAS",
                modifier = Modifier.padding(
                    horizontal = 14.dp,
                    vertical = 9.dp
                ),
                color = FormGreen,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Nueva cita",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = FormText
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Agenda una nueva consulta médica.",
            color = FormGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        FormSectionTitle("Información del paciente")

        Spacer(modifier = Modifier.height(14.dp))

        AppointmentField(
            label = "Nombre del paciente",
            value = patientName,
            onValueChange = { patientName = it }
        )

        AppointmentField(
            label = "Nombre del médico",
            value = doctorName,
            onValueChange = { doctorName = it }
        )

        // Selector de especialidad médica
        ExposedDropdownMenuBox(
            expanded = specialtyExpanded,
            onExpandedChange = {
                specialtyExpanded = !specialtyExpanded
            },
            modifier = Modifier.padding(bottom = 13.dp)
        ) {
            OutlinedTextField(
                value = specialty,
                onValueChange = {},
                readOnly = true,
                label = { Text("Especialidad médica") },
                placeholder = {
                    Text("Selecciona una especialidad")
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = specialtyExpanded
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(
                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                    ),
                shape = RoundedCornerShape(14.dp),
                colors = formFieldColors()
            )

            ExposedDropdownMenu(
                expanded = specialtyExpanded,
                onDismissRequest = {
                    specialtyExpanded = false
                }
            ) {
                specialties.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            specialty = option
                            specialtyExpanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        FormSectionTitle("Fecha y horario")

        Spacer(modifier = Modifier.height(14.dp))

        OutlinedTextField(
            value = date,
            onValueChange = {},
            readOnly = true,
            label = { Text("Fecha de la cita") },
            placeholder = { Text("Selecciona una fecha") },
            trailingIcon = {
                Text(
                    text = "▦",
                    color = FormGreen,
                    fontSize = 24.sp,
                    modifier = Modifier.padding(end = 12.dp)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showDatePicker = true },
            shape = RoundedCornerShape(14.dp),
            colors = formFieldColors()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = { showDatePicker = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = FormGreen
            )
        ) {
            Text("Abrir calendario")
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = time,
            onValueChange = {},
            readOnly = true,
            label = { Text("Hora de la cita") },
            placeholder = { Text("Selecciona una hora") },
            trailingIcon = {
                Text(
                    text = "◷",
                    color = FormGreen,
                    fontSize = 25.sp,
                    modifier = Modifier.padding(end = 12.dp)
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { showTimePicker = true },
            shape = RoundedCornerShape(14.dp),
            colors = formFieldColors()
        )

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = { showTimePicker = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = FormGreen
            )
        ) {
            Text("Elegir horario")
        }

        Spacer(modifier = Modifier.height(28.dp))

        FormSectionTitle("Detalles de la consulta")

        Spacer(modifier = Modifier.height(14.dp))

        AppointmentField(
            label = "Motivo de consulta",
            value = reason,
            onValueChange = { reason = it },
            singleLine = false
        )

        if (errorMessage.isNotEmpty()) {
            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                color = Color(0xFFFFEBEE),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text(
                    text = errorMessage,
                    color = Color(0xFFC62828),
                    fontSize = 13.sp,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                when {
                    patientName.isBlank() ||
                            doctorName.isBlank() ||
                            specialty.isBlank() ||
                            date.isBlank() ||
                            time.isBlank() ||
                            reason.isBlank() -> {
                        errorMessage =
                            "Completa todos los campos obligatorios."
                    }

                    else -> {
                        errorMessage = ""

                        onSave(
                            AppointmentEntity(
                                patientName = patientName.trim(),
                                doctorName = doctorName.trim(),
                                specialty = specialty.trim(),
                                date = date,
                                time = time,
                                reason = reason.trim()
                            )
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = FormGreen
            )
        ) {
            Text(
                text = "Guardar cita",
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
                contentColor = FormGreen
            )
        ) {
            Text("Cancelar")
        }

        Spacer(modifier = Modifier.height(12.dp))
    }

    // Calendario
    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()

        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },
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
                    Text("Aceptar", color = FormGreen)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Cancelar", color = FormGray)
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
                    selectedDayContainerColor = FormGreen,
                    todayDateBorderColor = FormGreen,
                    todayContentColor = FormGreen
                )
            )
        }
    }

    // Reloj con fondo claro y números visibles
    if (showTimePicker) {
        val timePickerState = rememberTimePickerState(
            initialHour = 10,
            initialMinute = 0,
            is24Hour = true
        )

        AlertDialog(
            onDismissRequest = {
                showTimePicker = false
            },
            title = {
                Text(
                    "Seleccionar horario",
                    color = FormGreen,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                TimePicker(
                    state = timePickerState,
                    colors = TimePickerDefaults.colors(
                        clockDialColor = Color(0xFFF1F8F2),
                        selectorColor = FormGreen,
                        clockDialSelectedContentColor = Color.White,
                        clockDialUnselectedContentColor = FormText,
                        timeSelectorSelectedContainerColor = FormLightGreen,
                        timeSelectorUnselectedContainerColor = FormBackground,
                        timeSelectorSelectedContentColor = FormGreen,
                        timeSelectorUnselectedContentColor = FormText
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
                    Text("Aceptar", color = FormGreen)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showTimePicker = false
                    }
                ) {
                    Text("Cancelar", color = FormGray)
                }
            },
            containerColor = Color.White
        )
    }
}

@Composable
private fun FormSectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 17.sp,
        fontWeight = FontWeight.Bold,
        color = FormGreen
    )
}

@Composable
fun AppointmentField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    singleLine: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = { Text("Ingresa $label") },
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 13.dp),
        singleLine = singleLine,
        minLines = if (singleLine) 1 else 3,
        shape = RoundedCornerShape(14.dp),
        colors = formFieldColors()
    )
}

@Composable
private fun formFieldColors() =
    OutlinedTextFieldDefaults.colors(
        focusedBorderColor = FormGreen,
        unfocusedBorderColor = FormBorder,
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White,
        disabledContainerColor = Color.White,
        focusedTextColor = FormText,
        unfocusedTextColor = FormText,
        focusedLabelColor = FormGreen,
        unfocusedLabelColor = FormGray,
        focusedPlaceholderColor = FormGray,
        unfocusedPlaceholderColor = FormGray,
        cursorColor = FormGreen
    )
