package ru.otus.compose.workshop.shaders.spotlight.finish

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos

/**
 * Время в секундах для анимированных шейдеров. Обновляется каждый кадр, пока [isRunning] = true.
 *
 * Возвращаем [State], а не Float: значение читается внутри graphicsLayer { },
 * поэтому каждый кадр перерисовывается только слой, без рекомпозиции экрана.
 */
@Composable
fun rememberShaderTime(isRunning: Boolean = true): State<Float> {
    val time = remember { mutableFloatStateOf(0f) }
    LaunchedEffect(isRunning) {
        if (!isRunning) return@LaunchedEffect
        val startNanos = withFrameNanos { it } - (time.floatValue * NanosPerSecond).toLong()
        while (true) {
            withFrameNanos { frameNanos ->
                time.floatValue = (frameNanos - startNanos) / NanosPerSecond
            }
        }
    }
    return time
}

private const val NanosPerSecond = 1_000_000_000f
