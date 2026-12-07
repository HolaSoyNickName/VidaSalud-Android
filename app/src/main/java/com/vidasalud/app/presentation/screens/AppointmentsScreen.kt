
package com.vidasalud.app.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vidasalud.app.data.database.AppointmentEntity

private val ListGreen = Color(0xFF2E7D32)
private val ListLightGreen = Color(0xFFE8F5E9)
private val ListBackground = Color(0xFFF5F8F5)
private val ListText = Color(0xFF26332A)
private val ListGray = Color(0xFF68766D)
private val ListBorder = Color(0xFFE1E9E1)

@Composable
fun AppointmentsScreen(
    appointments: List<AppointmentEntity>,
    onEdit: (AppointmentEntity) -> Unit,
    onDelete: (AppointmentEntity) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ListBackground)
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {
        Surface(
            color = ListLightGreen,
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "VIDASALUD  •  CONTROL MÉDICO",
                modifier = Modifier.padding(
                    horizontal = 14.dp,
                    vertical = 9.dp
                ),
                color = ListGreen,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Mis citas médicas",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = ListGreen
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Consulta y administra tus citas registradas.",
            fontSize = 14.sp,
            color = ListGray
        )

        Spacer(modifier = Modifier.height(22.dp))

        // Resumen de citas
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 2.dp
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Tus citas registradas",
                        fontSize = 14.sp,
                        color = ListGray
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Total de citas",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = ListText
                    )
                }

                Surface(
                    color = ListLightGreen,
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = appointments.size.toString(),
                        modifier = Modifier.padding(
                            horizontal = 19.dp,
                            vertical = 10.dp
                        ),
                        color = ListGreen,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        if (appointments.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        color = ListLightGreen,
                        shape = RoundedCornerShape(24.dp)
                    ) {
                        Text(
                            text = "＋",
                            modifier = Modifier.padding(
                                horizontal = 23.dp,
                                vertical = 13.dp
                            ),
                            fontSize = 35.sp,
                            color = ListGreen
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Aún no tienes citas",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = ListText
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Tus próximas consultas aparecerán aquí.",
                        fontSize = 13.sp,
                        color = ListGray
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 12.dp)
            ) {
                items(
                    items = appointments,
                    key = { it.id }
                ) { appointment ->
                    AppointmentCard(
                        appointment = appointment,
                        onEdit = { onEdit(appointment) },
                        onDelete = { onDelete(appointment) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = ListGreen
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                ListGreen
            )
        ) {
            Text(
                text = "Volver al inicio",
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp
            )
        }
    }
}

@Composable
private fun AppointmentCard(
    appointment: AppointmentEntity,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    val statusColor = when (appointment.status) {
        "Confirmada" -> Color(0xFF1565C0)
        "Completada" -> Color(0xFF2E7D32)
        "Cancelada" -> Color(0xFFC62828)
        else -> Color(0xFFB26A00)
    }

    val statusBackground = when (appointment.status) {
        "Confirmada" -> Color(0xFFE3F2FD)
        "Completada" -> Color(0xFFE8F5E9)
        "Cancelada" -> Color(0xFFFFEBEE)
        else -> Color(0xFFFFF3E0)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = appointment.patientName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = ListGreen
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = appointment.specialty,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Medium,
                        color = ListGray
                    )
                }

                Surface(
                    color = statusBackground,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = appointment.status,
                        modifier = Modifier.padding(
                            horizontal = 10.dp,
                            vertical = 7.dp
                        ),
                        color = statusColor,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(color = ListBorder)

            Spacer(modifier = Modifier.height(14.dp))

            AppointmentDetail(
                label = "Médico",
                value = appointment.doctorName
            )

            AppointmentDetail(
                label = "Fecha",
                value = appointment.date
            )

            AppointmentDetail(
                label = "Hora",
                value = appointment.time
            )

            AppointmentDetail(
                label = "Motivo",
                value = appointment.reason
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onEdit,
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ListGreen,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Text(
                        text = "Editar",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                OutlinedButton(
                    onClick = {
                        showDeleteDialog = true
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFFC62828)
                    ),
                    border = androidx.compose.foundation.BorderStroke(
                        1.dp,
                        Color(0xFFC62828)
                    ),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Text(
                        text = "Eliminar",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = {
                showDeleteDialog = false
            },
            containerColor = Color.White,
            title = {
                Text(
                    text = "Eliminar cita",
                    color = ListText,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = "¿Estás seguro de que deseas eliminar la cita de ${appointment.patientName}?",
                    color = ListGray
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onDelete()
                        showDeleteDialog = false
                    }
                ) {
                    Text(
                        "Eliminar",
                        color = Color(0xFFC62828),
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteDialog = false
                    }
                ) {
                    Text(
                        "Cancelar",
                        color = ListGreen
                    )
                }
            }
        )
    }
}

@Composable
private fun AppointmentDetail(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 9.dp),
        verticalAlignment = Alignment.Top
    ) {
        Text(
            text = label,
            modifier = Modifier.width(76.dp),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = ListGray
        )

        Text(
            text = value,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = ListText
        )
    }
}
