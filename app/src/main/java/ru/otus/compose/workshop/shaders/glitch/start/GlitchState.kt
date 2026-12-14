package ru.otus.compose.workshop.shaders.glitch.start

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import kotlin.random.Random

/**
 * Состояние глитча: [intensity] от 1 до 0 и случайное число [realRandom] на каждый кадр.
 *
 * Один вызов [glitch] проигрывает две вспышки: короткую (200 мс) и длинную (500 мс).
 *
 * Task:
 * - Пока кнопка только увеличивает счётчик запусков, а intensity всегда 0
 * - Раскомментируем LaunchedEffect: на каждый запуск проигрываем таймлайн длиной 1 секунда
 * - На каждом кадре считаем intensity по таймлайну и берём новое случайное число
 * - В конце сбрасываем intensity в 0, чтобы шейдер отключился
 */
@Stable
class GlitchState {

    var intensity: Float by mutableFloatStateOf(0f)
        private set

    var realRandom: Float by mutableFloatStateOf(0f)
        private set

    val isGlitching: Boolean get() = intensity > 0f

    internal var launches: Int by mutableIntStateOf(0)
        private set

    fun glitch() {
        launches++
    }

    internal fun publish(intensity: Float, realRandom: Float) {
        this.intensity = intensity
        this.realRandom = realRandom
    }
}

@Composable
fun rememberGlitchState(glitchOnStart: Boolean = false): GlitchState {
    val state = remember { GlitchState() }

    LaunchedEffect(state) {
        if (glitchOnStart) state.glitch()
    }

    // Every glitch() call changes launches and restarts this effect.
//    LaunchedEffect(state.launches) {
//        if (state.launches == 0) return@LaunchedEffect
//        var startNanos = 0L
//        var elapsedMillis = 0L
//        while (elapsedMillis < GlitchDurationMillis) {
//            // Suspend until the next frame and publish the values for it.
//            withFrameNanos { frameNanos ->
//                if (startNanos == 0L) startNanos = frameNanos
//                elapsedMillis = (frameNanos - startNanos) / NanosPerMilli
//                state.publish(glitchIntensityAt(elapsedMillis), Random.nextFloat())
//            }
//        }
//        // Turn the shader off at the end.
//        state.publish(intensity = 0f, realRandom = 0f)
//    }

    return state
}

/** Таймлайн: вспышка 200 мс, пауза до 500 мс, вспышка ещё 500 мс. */
private fun glitchIntensityAt(elapsedMillis: Long): Float {
    return when {
        elapsedMillis < FirstBurstMillis ->
            1f - elapsedMillis / FirstBurstMillis.toFloat()

        elapsedMillis < SecondBurstStartMillis -> 0f

        elapsedMillis < GlitchDurationMillis ->
            1f - (elapsedMillis - SecondBurstStartMillis) / SecondBurstMillis.toFloat()

        else -> 0f
    }
}

private const val FirstBurstMillis = 200L
private const val SecondBurstStartMillis = 500L
private const val SecondBurstMillis = 500L
private const val GlitchDurationMillis = SecondBurstStartMillis + SecondBurstMillis
private const val NanosPerMilli = 1_000_000L
