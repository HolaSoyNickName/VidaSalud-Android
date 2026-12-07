package com.vidasalud.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import com.vidasalud.app.data.database.AppDatabase
import com.vidasalud.app.data.repository.AppointmentRepository
import com.vidasalud.app.navigation.AppNavigation
import com.vidasalud.app.ui.theme.VidaSaludTheme
import com.vidasalud.app.viewmodel.AppointmentViewModel
import com.vidasalud.app.viewmodel.AppointmentViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = AppointmentRepository(
            database.appointmentDao()
        )
        val factory = AppointmentViewModelFactory(repository)
        setContent {
            VidaSaludTheme {
                val appointmentViewModel: AppointmentViewModel =
                    viewModel(factory = factory)
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    AppNavigation(
                        viewModel = appointmentViewModel
                    )
                }
            }
        }
    }
}
