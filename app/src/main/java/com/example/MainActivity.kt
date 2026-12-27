package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.example.data.local.NakshatraDatabase
import com.example.data.local.PreferencesManager
import com.example.data.repository.ProfileRepository
import com.example.ui.NakshatraApp
import com.example.ui.viewmodel.NakshatraViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = NakshatraDatabase.getInstance(applicationContext)
        val preferencesManager = PreferencesManager(applicationContext)
        val repository = ProfileRepository(
            appContext = applicationContext,
            profileDao = database.profileDao(),
            preferencesManager = preferencesManager
        )
        val viewModel = ViewModelProvider(
            this,
            NakshatraViewModel.Factory(repository)
        )[NakshatraViewModel::class.java]

        setContent {
            NakshatraApp(viewModel = viewModel)
        }
    }
}
