package ru.otus.compose.workshop.examples.canvas

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun ShimmerCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
) {
    val transition = rememberInfiniteTransition(label = "shimmer")
    val phase by transition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "phase"
    )

    Box(
        modifier = modifier
            .height(120.dp)
            .fillMaxWidth()
            .drawWithCache {
                val r = cornerRadius.toPx()
                val clipPath = Path().apply {
                    addRoundRect(
                        RoundRect(
                            left = 0f,
                            top = 0f,
                            right = size.width,
                            bottom = size.height,
                            cornerRadius = CornerRadius(r, r)
                        )
                    )
                }

                val base = Color(0xFFE9E9ED)
                val highlight = Color(0xFFF7F7FB)

                val bandWidthPx = size.minDimension * 0.35f
                val shimmerBrush = Brush.linearGradient(
                    colors = listOf(base, highlight, base),
                    start = Offset.Zero,
                    end = Offset(bandWidthPx, bandWidthPx)
                )

                onDrawBehind {
                    drawPath(path = clipPath, color = base)
                    val travel = size.width + bandWidthPx
                    val x = (phase + 1f) * travel - bandWidthPx

                    withTransform({
                        clipPath(clipPath)
                        translate(left = x, top = 0f)
                    }) {
                        drawRect(brush = shimmerBrush, size = size)
                    }
                }
            }
    )
}

@Preview
@Composable
fun ShimmerCardPreview() {
    Surface {
        ShimmerCard(modifier = Modifier.padding(16.dp))
    }
}