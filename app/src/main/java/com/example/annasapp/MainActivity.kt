package com.example.annasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.annasapp.ui.chapters.HeroChapter
import com.example.annasapp.ui.chapters.LoveLetterChapter
import com.example.annasapp.ui.chapters.OurStoryChapter
import com.example.annasapp.ui.chapters.PhotoChapter
import com.example.annasapp.ui.chapters.QuizChapter
import com.example.annasapp.ui.components.PageIndicator
import com.example.annasapp.ui.components.RadaCompanion
import com.example.annasapp.ui.theme.AnnasAppTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

private const val CHAPTER_COUNT = 8

private val CORNFLOWER_WOOFS = listOf(
    "Woof! (I think you're pretty too!) 🐾",
    "Woof! (C'mon, let's go for a walk!) 🐾",
    "Woof! (You smell nice.) 🐾",
    "Woof! (Pet me.) 🐾"
)

private val GOTH_WOOFS = listOf(
    "Woof! (You're my favorite dark soul.) 🦇",
    "Woof! (C'mon, feed me.) 🦇",
    "Woof! (I too stare into the void.) 🦇",
    "Woof! (The darkness is cozy, actually.) 🦇"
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
        Box(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                snackbarHost = { SnackbarHost(snackbarHostState) },
                bottomBar = {
                    Column(
                        modifier = Modifier.background(MaterialTheme.colorScheme.background)
                    ) {
                        PageIndicator(
                            pageCount   = CHAPTER_COUNT,
                            currentPage = pagerState.currentPage,
                            isGothMode  = isGothMode,
                            modifier    = Modifier.align(Alignment.CenterHorizontally)
                        )
                        RadaCompanion(
                            isGothMode = isGothMode,
                            onWoof     = {
                                val messages = if (isGothMode) GOTH_WOOFS else CORNFLOWER_WOOFS
                                showSnackbar(messages.random())
                            }
                        )
                    }
                }
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding)) {
                    HorizontalPager(
                        state    = pagerState,
                        modifier = Modifier.fillMaxSize()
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
                                cornflowerBody  = "Strong. Independent. Ukrainian. And now — apparently — a knitter. There's nothing you can't do. 🇺🇦",
                                gothTitle       = "The Shadow Artisan",
                                gothBody        = "She studies. She creates. She knits in the dark. Terrifying. Impressive. Perfect. 🇺🇦",
                                isGothMode      = isGothMode
                            )
                            5 -> OurStoryChapter(isGothMode = isGothMode)
                            6 -> QuizChapter(
                                isGothMode    = isGothMode,
                                onWrongAnswer = { msg -> showSnackbar(msg) },
                                onComplete    = { /* letter always accessible by swiping */ }
                            )
                            7 -> LoveLetterChapter(isGothMode = isGothMode)
                            else -> HeroChapter(isGothMode = isGothMode)
                        }
                    }

                    // Floating goth toggle — top-right corner, over the pager
                    IconButton(
                        onClick  = ::onToggleGoth,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .statusBarsPadding()
                            .padding(4.dp)
                            .background(Color.Black.copy(alpha = 0.22f), CircleShape)
                    ) {
                        Icon(
                            imageVector        = if (isGothMode) Icons.Default.LightMode else Icons.Default.Nightlight,
                            contentDescription = "Toggle Mode",
                            tint               = Color.White
                        )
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
