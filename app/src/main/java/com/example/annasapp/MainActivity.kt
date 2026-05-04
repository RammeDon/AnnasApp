package com.example.annasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.annasapp.ui.chapters.HeroChapter
import com.example.annasapp.ui.chapters.LoveLetterChapter
import com.example.annasapp.ui.chapters.OurStoryChapter
import com.example.annasapp.ui.chapters.PhotoChapter
import com.example.annasapp.ui.chapters.QuizChapter
import com.example.annasapp.ui.components.AppBackground
import com.example.annasapp.ui.components.ModeTogglePill
import com.example.annasapp.ui.components.PageIndicator
import com.example.annasapp.ui.components.RadaCompanion
import com.example.annasapp.ui.theme.AnnasAppTheme
import com.example.annasapp.ui.theme.AppPalette
import com.example.annasapp.ui.theme.Elevation
import com.example.annasapp.ui.theme.EyebrowTextStyle
import com.example.annasapp.ui.theme.Spacing
import com.example.annasapp.ui.theme.softShadow
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val CHAPTER_COUNT = 8

private val CORNFLOWER_WOOFS = listOf(
    "Woof! I think you're pretty too!",
    "Woof! C'mon, let's go for a walk!",
    "Woof! You smell nice.",
    "Woof! Pet me."
)

private val GOTH_WOOFS = listOf(
    "Woof! You're my favorite dark soul.",
    "Woof! C'mon, feed me.",
    "Woof! I too stare into the void.",
    "Woof! The darkness is cozy, actually."
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { MainScreen() }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainScreen() {
    var isGothMode          by rememberSaveable { mutableStateOf(false) }
    var transitionActive    by remember { mutableStateOf(false) }
    var transitionGoingDark by remember { mutableStateOf(true) }

    val transitionAlpha by animateFloatAsState(
        targetValue   = if (transitionActive) 1f else 0f,
        animationSpec = tween(durationMillis = 200, easing = LinearEasing),
        label         = "goth_transition"
    )

    val snackbarHostState = remember { SnackbarHostState() }
    val scope             = rememberCoroutineScope()
    val pagerState        = rememberPagerState(pageCount = { CHAPTER_COUNT })
    val radaScrollState   = rememberScrollState()

    fun onToggleGoth() {
        if (transitionActive) return
        scope.launch {
            transitionGoingDark = !isGothMode
            transitionActive    = true
            delay(200)
            isGothMode         = !isGothMode
            delay(60)
            transitionActive   = false
        }
    }

    fun showSnackbar(message: String) {
        scope.launch { snackbarHostState.showSnackbar(message) }
    }

    AnnasAppTheme(isGothMode = isGothMode) {
        AppBackground(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.fillMaxSize()) {
                Scaffold(
                    containerColor = Color.Transparent,
                    contentColor   = MaterialTheme.colorScheme.onBackground,
                    snackbarHost   = { ElegantSnackbarHost(snackbarHostState) },
                    topBar         = {
                        TributeTopBar(
                            isGothMode   = isGothMode,
                            onToggleMode = ::onToggleGoth
                        )
                    },
                    floatingActionButton = {
                        WoofButton(isGothMode = isGothMode) {
                            val messages = if (isGothMode) GOTH_WOOFS else CORNFLOWER_WOOFS
                            showSnackbar(messages.random())
                        }
                    },
                    bottomBar = {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Transparent)
                        ) {
                            PageIndicator(
                                pageCount   = CHAPTER_COUNT,
                                currentPage = pagerState.currentPage,
                                isGothMode  = isGothMode,
                                modifier    = Modifier.align(Alignment.CenterHorizontally)
                            )
                            RadaCompanion(
                                scrollState = radaScrollState,
                                isGothMode  = isGothMode,
                                modifier    = Modifier.padding(start = 8.dp)
                            )
                        }
                    }
                ) { innerPadding ->
                    HorizontalPager(
                        state    = pagerState,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) { page ->
                        when (page) {
                            0 -> HeroChapter(isGothMode = isGothMode)
                            1 -> PhotoChapter(
                                photoRes        = R.drawable.anna_slay,
                                cornflowerTitle = "Mrs. Knowledge",
                                cornflowerBody  = "The way you carry yourself — effortlessly, unapologetically you. There's nobody like you.",
                                gothTitle       = "The Scholar of Shadows",
                                gothBody        = "You walk into a room and the whole vibe shifts. Dark academia could never.",
                                isGothMode      = isGothMode
                            )
                            2 -> PhotoChapter(
                                photoRes        = R.drawable.anna_look,
                                cornflowerTitle = "I love the way\nyou look at me.",
                                cornflowerBody  = "",
                                gothTitle       = "I love the way\nyou look at me.",
                                gothBody        = "",
                                isGothMode      = isGothMode,
                                minimalText     = true
                            )
                            3 -> PhotoChapter(
                                photoRes        = R.drawable.anna_laugh,
                                cornflowerTitle = "That Laugh",
                                cornflowerBody  = "Your smile is to die for. But your laugh? Your laugh is the best sound in the world.",
                                gothTitle       = "A Laugh That Wakes The Dead",
                                gothBody        = "Your laugh echoes. It haunts me. In the best way possible.",
                                isGothMode      = isGothMode
                            )
                            4 -> PhotoChapter(
                                photoRes        = R.drawable.anna_knit,
                                cornflowerTitle = "Mrs. Knowledge,\nNow Knitting",
                                cornflowerBody  = "Strong. Independent. Ukrainian. And now — apparently — a knitter. There's nothing you can't do.",
                                gothTitle       = "The Shadow Artisan",
                                gothBody        = "She studies. She creates. She knits in the dark. Terrifying. Impressive. Perfect.",
                                isGothMode      = isGothMode
                            )
                            5 -> OurStoryChapter(isGothMode = isGothMode)
                            6 -> QuizChapter(
                                isGothMode    = isGothMode,
                                onWrongAnswer = { msg -> showSnackbar(msg) },
                                onComplete    = { }
                            )
                            7 -> LoveLetterChapter(isGothMode = isGothMode)
                            else -> HeroChapter(isGothMode = isGothMode)
                        }
                    }
                }

                // Goth transition overlay — renders above everything, consumes touches during animation
                if (transitionAlpha > 0.01f) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .alpha(transitionAlpha)
                            .background(if (transitionGoingDark) Color.Black else Color.White)
                            .pointerInput(Unit) {
                                awaitPointerEventScope {
                                    while (true) { awaitPointerEvent() }
                                }
                            }
                    )
                }
            }
        }
    }
}

/* -------------------------------------------------------------------------- */
/*  Top app bar                                                                */
/* -------------------------------------------------------------------------- */

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TributeTopBar(isGothMode: Boolean, onToggleMode: () -> Unit) {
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
/*  Woof FAB                                                                   */
/* -------------------------------------------------------------------------- */

@Composable
private fun WoofButton(isGothMode: Boolean, onClick: () -> Unit) {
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
                .border(width = 1.dp, color = palette.accentWarm.copy(alpha = 0.45f), shape = CircleShape)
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
/*  Snackbar                                                                   */
/* -------------------------------------------------------------------------- */

@Composable
private fun ElegantSnackbarHost(state: SnackbarHostState) {
    val palette = AppPalette.current
    val shape   = RoundedCornerShape(20.dp)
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
