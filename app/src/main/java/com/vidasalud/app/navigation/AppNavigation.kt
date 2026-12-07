package com.vidasalud.app.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vidasalud.app.data.database.AppointmentEntity
import com.vidasalud.app.presentation.screens.HomeScreen
import com.vidasalud.app.presentation.screens.AddAppointmentScreen
import com.vidasalud.app.presentation.screens.AppointmentsScreen
import com.vidasalud.app.presentation.screens.EditAppointmentScreen
import com.vidasalud.app.viewmodel.AppointmentViewModel

@Composable
fun AppNavigation(
    viewModel: AppointmentViewModel
) {

    val navController = rememberNavController()
    val appointments by viewModel.appointments.collectAsState()
    val message by viewModel.message.collectAsState()
    val snackbarHostState = remember {
        SnackbarHostState()
    }

    val selectedAppointment = remember {
        mutableStateOf<AppointmentEntity?>(null)
    }

    // Mostrar mensajes de las operaciones CRUD
    LaunchedEffect(message) {
        message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            // INICIO
            composable("home") {

                HomeScreen(
                    appointmentCount = appointments.size,
                    onNewAppointment = {
                        navController.navigate("add")
                    },
                    onViewAppointments = {
                        navController.navigate("appointments")
                    }
                )
            }

            // REGISTRAR CITA
            composable("add") {

                AddAppointmentScreen(
                    onSave = { appointment ->
                        viewModel.insertAppointment(appointment)
                        navController.popBackStack()
                    },
                    onCancel = {
                        navController.popBackStack()
                    }
                )
            }

            // CONSULTAR CITAS
            composable("appointments") {

                AppointmentsScreen(
                    appointments = appointments,
                    onEdit = { appointment ->
                        selectedAppointment.value = appointment
                        navController.navigate("edit/${appointment.id}")
                    },
                    onDelete = { appointment ->
                        viewModel.deleteAppointment(appointment)
                    },
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }

            // EDITAR CITA
            composable(
                route = "edit/{appointmentId}",
                arguments = listOf(
                    navArgument("appointmentId") {
                        type = NavType.IntType
                    }
                )
            ) {

                val appointment = selectedAppointment.value

                if (appointment != null) {

                    EditAppointmentScreen(
                        appointment = appointment,
                        onSave = { updatedAppointment ->
                            viewModel.updateAppointment(updatedAppointment)
                            selectedAppointment.value = null
                            navController.popBackStack()
                        },
                        onCancel = {
                            selectedAppointment.value = null
                            navController.popBackStack()
                        }
                    )
                }
            }
        }
    }
}
