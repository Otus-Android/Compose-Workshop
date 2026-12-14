package ru.otus.compose.workshop.shaders.spotlight.start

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
 *
 * Task:
 * - Пока время всегда 0, и пятно света стоит на месте
 * - Раскомментируем LaunchedEffect: на каждом кадре (withFrameNanos) пишем новое время в State
 * - При повторном включении продолжаем с того же значения, а не с нуля
 */
@Composable
fun rememberShaderTime(isRunning: Boolean = true): State<Float> {
    val time = remember { mutableFloatStateOf(0f) }

    // Restart the loop every time isRunning changes.
//    LaunchedEffect(isRunning) {
//        if (!isRunning) return@LaunchedEffect
//        // Shift the start back so the time continues from the last value.
//        val startNanos = withFrameNanos { it } - (time.floatValue * NanosPerSecond).toLong()
//        while (true) {
//            // Suspend until the next frame and write the elapsed seconds.
//            withFrameNanos { frameNanos ->
//                time.floatValue = (frameNanos - startNanos) / NanosPerSecond
//            }
//        }
//    }

    return time
}

private const val NanosPerSecond = 1_000_000_000f
