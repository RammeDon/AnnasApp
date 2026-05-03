package com.example.annasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.annasapp.ui.components.RadaCompanion
import com.example.annasapp.ui.components.TributeContent
import com.example.annasapp.ui.theme.AnnasAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var isGothMode by rememberSaveable { mutableStateOf(false) }
    val scrollState = rememberScrollState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    AnnasAppTheme(isGothMode = isGothMode) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                CenterAlignedTopAppBar(
                    title = {
                        Text(if (isGothMode) "Annasferatu" else "For Anna")
                    },
                    actions = {
                        IconButton(onClick = { isGothMode = !isGothMode }) {
                            Icon(
                                imageVector = if (isGothMode) Icons.Default.LightMode else Icons.Default.Nightlight,
                                contentDescription = "Toggle Theme"
                            )
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = {
                        scope.launch {
                            val message = if (isGothMode) {
                                "Woof! (You're my favorite dark soul!) 🦇"
                            } else {
                                "Woof! (I think you're pretty too!) 🐾"
                            }
                            snackbarHostState.showSnackbar(message)
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Pets,
                        contentDescription = "Woof"
                    )
                }
            },
            bottomBar = {
                RadaCompanion(
                    scrollState = scrollState,
                    isGothMode = isGothMode,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                TributeContent(
                    isGothMode = isGothMode,
                    scrollState = scrollState,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}
