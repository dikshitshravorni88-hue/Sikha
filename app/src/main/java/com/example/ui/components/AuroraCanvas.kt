package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.R
import com.example.ui.theme.AmethystGlow
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ElectricMagenta
import com.example.ui.theme.MidnightObsidian
import com.example.ui.theme.PureStardust
import com.example.ui.theme.RoseGlow
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class AmbientStar(
    val xFraction: Float,
    val yFraction: Float,
    val radiusPx: Float,
    val speedFactor: Float,
    val phaseOffset: Float,
    val colorIndex: Int,
)

private data class BurstParticle(
    val angleRad: Float,
    val speedFraction: Float,
    val sizePx: Float,
    val color: Color,
    val spinSpeed: Float,
    val isDiamond: Boolean,
)

@Composable
fun AuroraSilkBackdrop(
    modifier: Modifier = Modifier,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "aurora_backdrop")

    val breatheScale by infiniteTransition.animateFloat(
        initialValue = 1.03f,
        targetValue = 1.11f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 9000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "breathe_scale",
    )

    val driftProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "drift_progress",
    )

    val orbPulse by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 10000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "orb_pulse",
    )

    val stars = remember {
        val rng = Random(2026)
        List(34) {
            AmbientStar(
                xFraction = rng.nextFloat(),
                yFraction = rng.nextFloat(),
                radiusPx = 1.8f + rng.nextFloat() * 3.4f,
                speedFactor = 0.4f + rng.nextFloat() * 0.9f,
                phaseOffset = rng.nextFloat() * (2 * PI).toFloat(),
                colorIndex = rng.nextInt(3),
            )
        }
    }

    val backgroundColor = MaterialTheme.colorScheme.background

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColor),
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_aurora_silk_bg_1796477161221),
            contentDescription = stringResource(id = R.string.cd_aurora_backdrop),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = breatheScale
                    scaleY = breatheScale
                    alpha = 0.72f
                },
        )

        // Dynamic radial aurora glow orbs + floating stardust particles
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            // Soft center readability vignette
            drawRect(
                brush = Brush.radialGradient(
                    colors = listOf(
                        MidnightObsidian.copy(alpha = 0.56f),
                        MidnightObsidian.copy(alpha = 0.25f),
                        MidnightObsidian.copy(alpha = 0.72f),
                    ),
                    center = Offset(w * 0.5f, h * 0.48f),
                    radius = maxOf(w, h) * 0.85f,
                ),
            )

            // Drifting magenta orb
            val orb1Center = Offset(
                x = w * (0.22f + 0.14f * cos(orbPulse)),
                y = h * (0.24f + 0.08f * sin(orbPulse)),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ElectricMagenta.copy(alpha = 0.22f),
                        Color.Transparent,
                    ),
                    center = orb1Center,
                    radius = w * 0.58f,
                ),
                radius = w * 0.58f,
                center = orb1Center,
            )

            // Drifting champagne-gold orb
            val orb2Center = Offset(
                x = w * (0.78f + 0.12f * sin(orbPulse * 0.9f)),
                y = h * (0.72f + 0.09f * cos(orbPulse * 0.9f)),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        ChampagneGold.copy(alpha = 0.16f),
                        Color.Transparent,
                    ),
                    center = orb2Center,
                    radius = w * 0.52f,
                ),
                radius = w * 0.52f,
                center = orb2Center,
            )

            // Deep amethyst glow at bottom-left
            val orb3Center = Offset(
                x = w * (0.18f + 0.1f * sin(orbPulse + 1.4f)),
                y = h * (0.82f + 0.06f * cos(orbPulse + 1.4f)),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        AmethystGlow.copy(alpha = 0.20f),
                        Color.Transparent,
                    ),
                    center = orb3Center,
                    radius = w * 0.5f,
                ),
                radius = w * 0.5f,
                center = orb3Center,
            )

            // Gently rising and twinkling stardust
            stars.forEach { star ->
                val rawY = (star.yFraction - driftProgress * star.speedFactor) % 1f
                val normalizedY = if (rawY < 0f) rawY + 1f else rawY
                val swayX = star.xFraction + 0.025f * sin(orbPulse + star.phaseOffset)
                val twinkle = 0.25f + 0.75f * ((sin(orbPulse * 2f + star.phaseOffset) + 1f) * 0.5f)
                val starColor = when (star.colorIndex) {
                    0 -> ChampagneGold
                    1 -> RoseGlow
                    else -> PureStardust
                }
                val center = Offset(swayX * w, normalizedY * h)

                drawCircle(
                    color = starColor.copy(alpha = twinkle * 0.65f),
                    radius = star.radiusPx,
                    center = center,
                )
            }
        }
    }
}

@Composable
fun CelebrationBurstOverlay(
    burstTrigger: Int,
    modifier: Modifier = Modifier,
) {
    if (burstTrigger <= 0) return

    val progress = remember { Animatable(0f) }

    val particles = remember(burstTrigger) {
        val rng = Random(burstTrigger * 7919 + 42)
        val palette = listOf(
            ElectricMagenta,
            ChampagneGold,
            RoseGlow,
            PureStardust,
            AmethystGlow,
        )
        List(44) { index ->
            val baseAngle = (index.toFloat() / 44f) * (2f * PI.toFloat())
            val jitter = (rng.nextFloat() - 0.5f) * 0.35f
            BurstParticle(
                angleRad = baseAngle + jitter,
                speedFraction = 0.22f + rng.nextFloat() * 0.48f,
                sizePx = 6f + rng.nextFloat() * 11f,
                color = palette[rng.nextInt(palette.size)],
                spinSpeed = (rng.nextFloat() - 0.5f) * 320f,
                isDiamond = rng.nextBoolean(),
            )
        }
    }

    LaunchedEffect(burstTrigger) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1350, easing = FastOutSlowInEasing),
        )
    }

    val t = progress.value
    if (t >= 1f) return

    Canvas(modifier = modifier.fillMaxSize()) {
        val origin = Offset(size.width * 0.5f, size.height * 0.46f)
        val maxDistance = minOf(size.width, size.height) * 0.92f
        val fadeAlpha = (1f - ((t - 0.45f).coerceAtLeast(0f) / 0.55f)).coerceIn(0f, 1f)

        // Expanding subtle shockwave halo ring
        if (t < 0.65f) {
            val ringProgress = t / 0.65f
            drawCircle(
                color = ChampagneGold.copy(alpha = (1f - ringProgress) * 0.35f),
                radius = maxDistance * 0.58f * ringProgress,
                center = origin,
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = (1f - ringProgress) * 6f,
                ),
            )
        }

        particles.forEach { particle ->
            val travel = maxDistance * particle.speedFraction * t
            val gravityOffset = size.height * 0.16f * t * t
            val px = origin.x + cos(particle.angleRad) * travel
            val py = origin.y + sin(particle.angleRad) * travel + gravityOffset
            val scale = (1f - t * 0.45f).coerceAtLeast(0.2f)
            val currentSize = particle.sizePx * scale

            rotate(degrees = particle.spinSpeed * t, pivot = Offset(px, py)) {
                if (particle.isDiamond) {
                    drawFourPointSparkle(
                        center = Offset(px, py),
                        radius = currentSize,
                        color = particle.color.copy(alpha = fadeAlpha * 0.92f),
                    )
                } else {
                    drawCircle(
                        color = particle.color.copy(alpha = fadeAlpha * 0.88f),
                        radius = currentSize * 0.5f,
                        center = Offset(px, py),
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawFourPointSparkle(
    center: Offset,
    radius: Float,
    color: Color,
) {
    val inner = radius * 0.32f
    val path = Path().apply {
        moveTo(center.x, center.y - radius)
        lineTo(center.x + inner, center.y - inner)
        lineTo(center.x + radius, center.y)
        lineTo(center.x + inner, center.y + inner)
        lineTo(center.x, center.y + radius)
        lineTo(center.x - inner, center.y + inner)
        lineTo(center.x - radius, center.y)
        lineTo(center.x - inner, center.y - inner)
        close()
    }
    drawPath(path = path, color = color)
}
