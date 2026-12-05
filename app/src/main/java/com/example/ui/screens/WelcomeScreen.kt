package com.example.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.AmethystGlow
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DeepCrimsonRose
import com.example.ui.theme.ElectricMagenta
import com.example.ui.theme.GlassCardSurface
import com.example.ui.theme.PureStardust
import com.example.ui.theme.RoseGlow
import com.example.ui.theme.SoftGold
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun WelcomeScreen(
    onGetStartedClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val brandText = stringResource(id = R.string.landing_brand_name)

    val badgeAlpha = remember { Animatable(0f) }
    val sealScale = remember { Animatable(0.75f) }
    val sealAlpha = remember { Animatable(0f) }
    val subtitleAlpha = remember { Animatable(0f) }
    val ctaOffsetY = remember { Animatable(48f) }
    val ctaAlpha = remember { Animatable(0f) }

    val letterAlphas = remember(brandText) { List(brandText.length) { Animatable(0f) } }
    val letterOffsets = remember(brandText) { List(brandText.length) { Animatable(36f) } }

    LaunchedEffect(Unit) {
        launch {
            badgeAlpha.animateTo(1f, tween(480, easing = FastOutSlowInEasing))
        }
        launch {
            delay(80)
            sealAlpha.animateTo(1f, tween(520))
        }
        launch {
            delay(80)
            sealScale.animateTo(
                targetValue = 1f,
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow,
                ),
            )
        }
        brandText.indices.forEach { index ->
            launch {
                delay(180L + index * 55L)
                launch { letterAlphas[index].animateTo(1f, tween(340)) }
                launch {
                    letterOffsets[index].animateTo(
                        targetValue = 0f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMediumLow,
                        ),
                    )
                }
            }
        }
        launch {
            delay(560)
            subtitleAlpha.animateTo(1f, tween(520))
        }
        launch {
            delay(680)
            launch { ctaAlpha.animateTo(1f, tween(480)) }
            launch {
                ctaOffsetY.animateTo(
                    targetValue = 0f,
                    animationSpec = spring(
                        dampingRatio = Spring.DampingRatioLowBouncy,
                        stiffness = Spring.StiffnessLow,
                    ),
                )
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "welcome_motion")

    val floatOffsetY by infiniteTransition.animateFloat(
        initialValue = -8f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "float_offset_y",
    )

    val ringRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "ring_rotation",
    )

    val shimmerShift by infiniteTransition.animateFloat(
        initialValue = -220f,
        targetValue = 980f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "shimmer_shift",
    )

    val arrowNudge by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "arrow_nudge",
    )

    val dotPulse by infiniteTransition.animateFloat(
        initialValue = 0.45f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "dot_pulse",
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
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            // Top editorial pill badge
            Surface(
                shape = CircleShape,
                color = GlassCardSurface.copy(alpha = 0.72f),
                border = BorderStroke(
                    width = 1.dp,
                    brush = Brush.horizontalGradient(
                        listOf(
                            ElectricMagenta.copy(alpha = 0.55f),
                            ChampagneGold.copy(alpha = 0.45f),
                        ),
                    ),
                ),
                modifier = Modifier.graphicsLayer { alpha = badgeAlpha.value },
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .graphicsLayer { alpha = dotPulse }
                            .clip(CircleShape)
                            .background(ElectricMagenta),
                    )
                    Text(
                        text = stringResource(id = R.string.landing_badge),
                        style = MaterialTheme.typography.labelMedium,
                        color = SoftGold,
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Centerpiece floating crystal emblem + kinetic sikhakxy wordmark
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(216.dp)
                        .graphicsLayer {
                            translationY = floatOffsetY
                            scaleX = sealScale.value
                            scaleY = sealScale.value
                            alpha = sealAlpha.value
                        },
                ) {
                    // Counter-rotating luminous orbital rings
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val ringRadius = size.minDimension * 0.46f
                        rotate(degrees = ringRotation) {
                            drawCircle(
                                brush = Brush.sweepGradient(
                                    listOf(
                                        ElectricMagenta.copy(alpha = 0.85f),
                                        ChampagneGold.copy(alpha = 0.75f),
                                        Color.Transparent,
                                        AmethystGlow.copy(alpha = 0.65f),
                                        ElectricMagenta.copy(alpha = 0.85f),
                                    ),
                                ),
                                radius = ringRadius,
                                style = Stroke(width = 2.6.dp.toPx()),
                            )
                        }
                        rotate(degrees = -ringRotation * 0.65f) {
                            drawCircle(
                                brush = Brush.sweepGradient(
                                    listOf(
                                        Color.Transparent,
                                        ChampagneGold.copy(alpha = 0.45f),
                                        Color.Transparent,
                                        RoseGlow.copy(alpha = 0.45f),
                                        Color.Transparent,
                                    ),
                                ),
                                radius = ringRadius * 1.07f,
                                style = Stroke(width = 1.4.dp.toPx()),
                            )
                        }
                    }

                    // Sculptural 3D Crystal Heart artwork
                    Image(
                        painter = painterResource(id = R.drawable.img_crystal_heart_seal_1796477164163),
                        contentDescription = stringResource(id = R.string.cd_crystal_seal),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(168.dp)
                            .clip(CircleShape)
                            .border(
                                width = 1.5.dp,
                                brush = Brush.linearGradient(
                                    listOf(
                                        RoseGlow.copy(alpha = 0.65f),
                                        ChampagneGold.copy(alpha = 0.5f),
                                    ),
                                ),
                                shape = CircleShape,
                            ),
                    )
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Kinetic letter-by-letter shimmering wordmark: sikhakxy
                val titleBrush = Brush.linearGradient(
                    colors = listOf(
                        PureStardust,
                        RoseGlow,
                        ChampagneGold,
                        PureStardust,
                    ),
                    start = Offset(shimmerShift - 260f, 0f),
                    end = Offset(shimmerShift + 140f, 120f),
                )

                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.testTag("brand_title_sikhakxy"),
                ) {
                    brandText.forEachIndexed { index, char ->
                        Text(
                            text = char.toString(),
                            style = MaterialTheme.typography.displayLarge.copy(
                                brush = titleBrush,
                                fontWeight = FontWeight.ExtraBold,
                            ),
                            modifier = Modifier.graphicsLayer {
                                alpha = letterAlphas[index].value
                                translationY = letterOffsets[index].value
                            },
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Glowing accent bar
                Box(
                    modifier = Modifier
                        .width(72.dp)
                        .height(4.dp)
                        .graphicsLayer { alpha = subtitleAlpha.value }
                        .clip(CircleShape)
                        .background(
                            Brush.horizontalGradient(
                                listOf(ElectricMagenta, ChampagneGold),
                            ),
                        ),
                )

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = stringResource(id = R.string.landing_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .graphicsLayer { alpha = subtitleAlpha.value },
                )
            }

            Spacer(modifier = Modifier.height(36.dp))

            // Stylish animated Get Started CTA button
            GetStartedButton(
                onClick = onGetStartedClick,
                shimmerShift = shimmerShift,
                arrowNudge = arrowNudge,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 360.dp)
                    .graphicsLayer {
                        alpha = ctaAlpha.value
                        translationY = ctaOffsetY.value
                    },
            )
        }
    }
}

@Composable
private fun GetStartedButton(
    onClick: () -> Unit,
    shimmerShift: Float,
    arrowNudge: Float,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium,
        ),
        label = "cta_press_scale",
    )

    val buttonShape = RoundedCornerShape(32.dp)
    val gradientFill = Brush.horizontalGradient(
        colors = listOf(
            ElectricMagenta,
            DeepCrimsonRose,
            ElectricMagenta,
        ),
    )
    val shimmerBorder = Brush.linearGradient(
        colors = listOf(
            ChampagneGold.copy(alpha = 0.9f),
            RoseGlow.copy(alpha = 0.85f),
            PureStardust.copy(alpha = 0.95f),
            ChampagneGold.copy(alpha = 0.9f),
        ),
        start = Offset(shimmerShift - 200f, 0f),
        end = Offset(shimmerShift + 200f, 80f),
    )

    Box(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .shadow(
                elevation = 24.dp,
                shape = buttonShape,
                ambientColor = ElectricMagenta,
                spotColor = ElectricMagenta,
            )
            .clip(buttonShape)
            .background(gradientFill)
            .border(width = 1.6.dp, brush = shimmerBorder, shape = buttonShape)
            .minimumInteractiveComponentSize()
            .clickable(
                interactionSource = interactionSource,
                indication = ripple(color = PureStardust),
                onClick = onClick,
            )
            .testTag("get_started_button")
            .padding(horizontal = 28.dp, vertical = 18.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = Icons.Rounded.AutoAwesome,
                contentDescription = null,
                tint = SoftGold,
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = stringResource(id = R.string.button_get_started),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.8.sp,
                ),
                color = PureStardust,
            )
            Spacer(modifier = Modifier.width(12.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = stringResource(id = R.string.cd_arrow_forward),
                tint = PureStardust,
                modifier = Modifier
                    .size(22.dp)
                    .graphicsLayer { translationX = arrowNudge },
            )
        }
    }
}
