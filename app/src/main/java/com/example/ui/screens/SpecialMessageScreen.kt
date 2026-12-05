package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AmethystGlow
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DeepCrimsonRose
import com.example.ui.theme.ElectricMagenta
import com.example.ui.theme.GlassCardElevated
import com.example.ui.theme.GlassCardSurface
import com.example.ui.theme.PureStardust
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftGold
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SpecialMessageScreen(
    revealSequence: Int,
    sparkleCount: Int,
    onBackClick: () -> Unit,
    onReplayClick: () -> Unit,
    onCelebrateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBackClick)

    val fullMessage = stringResource(id = R.string.special_message_body)
    val words = remember(fullMessage) { fullMessage.split(" ") }

    val cardScale = remember { Animatable(0.88f) }
    val cardAlpha = remember { Animatable(0f) }
    val footerAlpha = remember { Animatable(0f) }
    var visibleWordCount by remember { mutableIntStateOf(0) }

    LaunchedEffect(revealSequence) {
        cardScale.snapTo(0.88f)
        cardAlpha.snapTo(0f)
        footerAlpha.snapTo(0f)
        visibleWordCount = 0

        launch {
            cardAlpha.animateTo(1f, tween(380, easing = FastOutSlowInEasing))
        }
        launch {
            cardScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow,
                ),
            )
        }

        delay(180)
        for (i in 1..words.size) {
            visibleWordCount = i
            delay(55)
        }

        footerAlpha.animateTo(1f, tween(420))
    }

    val infiniteTransition = rememberInfiniteTransition(label = "message_screen_motion")

    val borderSweep by infiniteTransition.animateFloat(
        initialValue = -300f,
        targetValue = 1100f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "border_sweep",
    )

    val heartBeat by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.12f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 850, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "heart_beat",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(horizontal = 20.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            // Top sleek navigation & brand header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Surface(
                    shape = CircleShape,
                    color = GlassCardSurface.copy(alpha = 0.78f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                ) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("back_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(id = R.string.cd_back_button),
                            tint = PureStardust,
                        )
                    }
                }

                Text(
                    text = stringResource(id = R.string.landing_brand_name),
                    style = MaterialTheme.typography.titleLarge.copy(
                        brush = Brush.horizontalGradient(
                            listOf(RoseGlow, ChampagneGold),
                        ),
                    ),
                )

                Surface(
                    shape = CircleShape,
                    color = GlassCardSurface.copy(alpha = 0.78f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                ) {
                    IconButton(
                        onClick = onReplayClick,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("replay_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Replay,
                            contentDescription = stringResource(id = R.string.cd_replay_button),
                            tint = SoftGold,
                        )
                    }
                }
            }

            // Centerpiece scrollable bold message card
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                val cardShape = RoundedCornerShape(32.dp)
                val animatedBorderBrush = Brush.linearGradient(
                    colors = listOf(
                        ElectricMagenta,
                        ChampagneGold,
                        AmethystGlow,
                        RoseGlow,
                        ElectricMagenta,
                    ),
                    start = Offset(borderSweep - 300f, 0f),
                    end = Offset(borderSweep + 300f, 650f),
                )

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .graphicsLayer {
                            scaleX = cardScale.value
                            scaleY = cardScale.value
                            alpha = cardAlpha.value
                        }
                        .shadow(
                            elevation = 28.dp,
                            shape = cardShape,
                            ambientColor = ElectricMagenta.copy(alpha = 0.55f),
                            spotColor = AmethystGlow.copy(alpha = 0.65f),
                        )
                        .clip(cardShape)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    GlassCardElevated.copy(alpha = 0.90f),
                                    GlassCardSurface.copy(alpha = 0.94f),
                                ),
                            ),
                        )
                        .border(width = 2.dp, brush = animatedBorderBrush, shape = cardShape)
                        .padding(horizontal = 24.dp, vertical = 32.dp),
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        // Glowing emblem pill header
                        Surface(
                            shape = CircleShape,
                            color = DeepCrimsonRose.copy(alpha = 0.28f),
                            border = BorderStroke(
                                width = 1.dp,
                                color = ElectricMagenta.copy(alpha = 0.6f),
                            ),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = stringResource(id = R.string.cd_verified_heart),
                                    tint = ElectricMagenta,
                                    modifier = Modifier
                                        .size(16.dp)
                                        .graphicsLayer {
                                            scaleX = heartBeat
                                            scaleY = heartBeat
                                        },
                                )
                                Text(
                                    text = stringResource(id = R.string.message_eyebrow),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = SoftGold,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(26.dp))

                        // Bold kinetic revealed special message (exact requested text)
                        val animatedMessage = buildAnnotatedString {
                            words.forEachIndexed { index, word ->
                                val isVisible = index < visibleWordCount
                                val isLatest = index == visibleWordCount - 1 && visibleWordCount < words.size
                                val color = when {
                                    isLatest -> ChampagneGold
                                    isVisible -> PureStardust
                                    else -> PureStardust.copy(alpha = 0.06f)
                                }
                                withStyle(
                                    style = SpanStyle(
                                        color = color,
                                        fontWeight = FontWeight.ExtraBold,
                                    ),
                                ) {
                                    append(word)
                                }
                                if (index < words.lastIndex) {
                                    append(" ")
                                }
                            }
                        }

                        Text(
                            text = animatedMessage,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 25.sp,
                                lineHeight = 37.sp,
                                letterSpacing = 0.1.sp,
                                shadow = Shadow(
                                    color = ElectricMagenta.copy(alpha = 0.35f),
                                    offset = Offset(0f, 3f),
                                    blurRadius = 14f,
                                ),
                            ),
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("special_message_text"),
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        HorizontalDivider(
                            modifier = Modifier
                                .fillMaxWidth(0.42f)
                                .graphicsLayer { alpha = footerAlpha.value },
                            thickness = 1.5.dp,
                            color = ChampagneGold.copy(alpha = 0.4f),
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.graphicsLayer { alpha = footerAlpha.value },
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = ChampagneGold,
                                modifier = Modifier.size(15.dp),
                            )
                            Text(
                                text = stringResource(id = R.string.message_footer_note),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            // Bottom interactive action bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedButton(
                    onClick = onReplayClick,
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(
                        width = 1.2.dp,
                        color = MaterialTheme.colorScheme.outline,
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = GlassCardSurface.copy(alpha = 0.72f),
                        contentColor = PureStardust,
                    ),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .minimumInteractiveComponentSize()
                        .testTag("replay_reveal_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Replay,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = stringResource(id = R.string.button_replay_reveal),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }

                Button(
                    onClick = onCelebrateClick,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricMagenta,
                        contentColor = PureStardust,
                    ),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                    modifier = Modifier
                        .weight(1.3f)
                        .minimumInteractiveComponentSize()
                        .testTag("celebrate_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = stringResource(id = R.string.cd_sparkle_icon),
                        tint = SoftGold,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (sparkleCount > 0) {
                            "${stringResource(id = R.string.button_send_sparkle)} · $sparkleCount"
                        } else {
                            stringResource(id = R.string.button_send_sparkle)
                        },
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}
