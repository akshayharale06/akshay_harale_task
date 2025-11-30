package com.example.holdingsapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.holdingsapp.presentation.ui.HoldingsScreen
import com.example.holdingsapp.presentation.viewmodel.HoldingsViewModel
import com.example.holdingsapp.ui.theme.AkshayHaraleTaskTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AkshayHaraleTaskTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val viewModel: HoldingsViewModel = hiltViewModel()
                    val toastMessage by viewModel.toastMessage.collectAsState()
                    
                    LaunchedEffect(toastMessage) {
                        toastMessage?.let { message ->
                            Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show()
                            viewModel.clearToastMessage()
                        }
                    }
                    
                    HoldingsScreen(viewModel = viewModel)
                }
            }
        }
    }
}