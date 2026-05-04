package com.example.annasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.annasapp.ui.components.AppBackground
import com.example.annasapp.ui.components.ModeTogglePill
import com.example.annasapp.ui.components.RadaCompanion
import com.example.annasapp.ui.components.TributeContent
import com.example.annasapp.ui.theme.AnnasAppTheme
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.Elevation
import com.example.annasapp.ui.theme.EyebrowTextStyle
import com.example.annasapp.ui.theme.Spacing
import com.example.annasapp.ui.theme.softShadow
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
    var isGothMode    by rememberSaveable { mutableStateOf(false) }
    val scrollState   = rememberScrollState()
    val snackbarHost  = remember { SnackbarHostState() }
    val scope         = rememberCoroutineScope()

    AnnasAppTheme(isGothMode = isGothMode) {
        AppBackground(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                containerColor       = Color.Transparent,
                contentColor         = MaterialTheme.colorScheme.onBackground,
                snackbarHost         = { ElegantSnackbarHost(snackbarHost) },
                topBar               = { TributeTopBar(isGothMode) { isGothMode = !isGothMode } },
                floatingActionButton = {
                    WoofButton(
                        isGothMode = isGothMode,
                        onClick = {
                            scope.launch {
                                snackbarHost.showSnackbar(woofMessageFor(isGothMode))
                            }
                        }
                    )
                },
                bottomBar = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .windowInsetsPadding(WindowInsets.navigationBars),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        RadaCompanion(
                            scrollState = scrollState,
                            isGothMode  = isGothMode,
                            modifier    = Modifier.padding(start = 16.dp)
                        )
                    }
                }
            ) { innerPadding ->
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color    = Color.Transparent
                ) {
                    TributeContent(
                        isGothMode  = isGothMode,
                        scrollState = scrollState,
                        modifier    = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Top app bar — eyebrow label + custom mode-toggle pill                     */
/* -------------------------------------------------------------------------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TributeTopBar(
    isGothMode: Boolean,
    onToggleMode: () -> Unit
) {
    val palette = AppPalette.current
    CenterAlignedTopAppBar(
        title = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text  = if (isGothMode) "VELVET GOTH" else "CORNFLOWER GARDEN",
                    style = EyebrowTextStyle.copy(color = palette.inkSoft)
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text  = if (isGothMode) "Annasferatu" else "For Anna",
                    style = MaterialTheme.typography.titleLarge.copy(color = palette.ink)
                )
            }
        },
        actions = {
            ModeTogglePill(
                isGothMode = isGothMode,
                onToggle   = onToggleMode,
                modifier   = Modifier.padding(end = 12.dp)
            )
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor         = Color.Transparent,
            scrolledContainerColor = Color.Transparent,
            titleContentColor      = palette.ink,
            actionIconContentColor = palette.inkSoft
        )
    )
}

/* -------------------------------------------------------------------------- */
/*  Woof FAB — custom paw vector + soft shadow                                */
/* -------------------------------------------------------------------------- */

@Composable
private fun WoofButton(
    isGothMode: Boolean,
    onClick: () -> Unit
) {
    val palette = AppPalette.current
    Box(
        modifier = Modifier
            .size(64.dp)
            .softShadow(level = Elevation.float, shape = CircleShape, color = palette.shadow)
    ) {
        FloatingActionButton(
            onClick           = onClick,
            shape             = CircleShape,
            containerColor    = palette.primary,
            contentColor      = if (isGothMode) palette.accentWarm else Color.White,
            elevation         = FloatingActionButtonDefaults.elevation(
                defaultElevation = 0.dp,
                pressedElevation = 0.dp,
                hoveredElevation = 0.dp,
                focusedElevation = 0.dp
            ),
            modifier = Modifier
                .fillMaxSize()
                .border(
                    width = 1.dp,
                    color = palette.accentWarm.copy(alpha = 0.45f),
                    shape = CircleShape
                )
        ) {
            Icon(
                painter            = painterResource(id = R.drawable.ic_paw),
                contentDescription = "Tap for a Woof from Rada",
                modifier           = Modifier.size(28.dp)
            )
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Snackbar — soft rounded glass-style instead of default                    */
/* -------------------------------------------------------------------------- */

@Composable
private fun ElegantSnackbarHost(state: SnackbarHostState) {
    val palette = AppPalette.current
    val shape = RoundedCornerShape(20.dp)
    SnackbarHost(state) { data ->
        Box(
            modifier = Modifier
                .padding(horizontal = Spacing.gutter, vertical = Spacing.lg)
                .softShadow(level = Elevation.lift, shape = shape, color = palette.shadow)
                .clip(shape)
                .background(palette.surface)
                .border(width = 1.dp, color = palette.border, shape = shape)
                .padding(horizontal = Spacing.lg, vertical = Spacing.md),
            contentAlignment = Alignment.CenterStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter            = painterResource(id = R.drawable.ic_paw),
                    contentDescription = null,
                    tint               = palette.primary,
                    modifier           = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(Spacing.md))
                Text(
                    text  = data.visuals.message,
                    style = MaterialTheme.typography.bodyMedium.copy(color = palette.ink)
                )
            }
        }
    }
}

private fun woofMessageFor(isGothMode: Boolean): String =
    if (isGothMode) "Woof — you're my favorite dark soul."
    else            "Woof — I think you're pretty too."
