package com.hoods.nexusai

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.content.ContextCompat
import androidx.navigation.compose.rememberNavController
import com.hoods.nexusai.ui.NoteViewModel
import com.hoods.nexusai.ui.navigation.NexusNavigation
import com.hoods.nexusai.ui.screens.AgentBottomSheet
import com.hoods.nexusai.ui.theme.NexusAiTheme
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean -> }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }

        setContent {
            NexusAiTheme {
                App()
            }
        }
    }
}

@Composable
private fun App() {
    val navController = rememberNavController()
    val viewModel: NoteViewModel = koinViewModel()
    val isAgentVisible by viewModel.isAgentVisible.collectAsState()

    NexusNavigation(navController, viewModel)

    if (isAgentVisible) {
        AgentBottomSheet(
            viewModel = viewModel,
            onDismiss = { viewModel.toggleAgentSheet(false) }
        )
    }
}