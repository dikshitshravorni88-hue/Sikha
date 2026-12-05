package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.SikhakxyScreen
import com.example.ui.SikhakxyViewModel
import com.example.ui.components.AuroraSilkBackdrop
import com.example.ui.components.CelebrationBurstOverlay
import com.example.ui.screens.SpecialMessageScreen
import com.example.ui.screens.WelcomeScreen
import com.example.ui.theme.SikhakxyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        setContent {
            SikhakxyTheme {
                SikhakxyApp()
            }
        }
    }
}

@Composable
fun SikhakxyApp(
    viewModel: SikhakxyViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        AuroraSilkBackdrop()

        AnimatedContent(
            targetState = uiState.currentScreen,
            transitionSpec = {
                if (targetState == SikhakxyScreen.MessageReveal) {
                    (fadeIn(tween(420)) +
                        scaleIn(initialScale = 0.90f, animationSpec = tween(420)) +
                        slideInVertically(animationSpec = tween(420)) { it / 12 })
                        .togetherWith(
                            fadeOut(tween(260)) +
                                scaleOut(targetScale = 1.06f, animationSpec = tween(260)),
                        )
                } else {
                    (fadeIn(tween(380)) +
                        scaleIn(initialScale = 0.94f, animationSpec = tween(380)))
                        .togetherWith(
                            fadeOut(tween(260)) +
                                slideOutVertically(animationSpec = tween(260)) { it / 12 },
                        )
                }
            },
            label = "sikhakxy_screen_transition",
        ) { screen ->
            when (screen) {
                SikhakxyScreen.Welcome -> {
                    WelcomeScreen(
                        onGetStartedClick = viewModel::openSpecialMessage,
                    )
                }
                SikhakxyScreen.MessageReveal -> {
                    SpecialMessageScreen(
                        revealSequence = uiState.revealSequence,
                        sparkleCount = uiState.sparkleCount,
                        onBackClick = viewModel::returnToWelcome,
                        onReplayClick = viewModel::replayReveal,
                        onCelebrateClick = viewModel::triggerCelebration,
                    )
                }
            }
        }

        CelebrationBurstOverlay(burstTrigger = uiState.burstTrigger)
    }
}
