package ru.otus.compose.workshop.shaders.glitch.finish

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer

/**
 * Накладывает [GLITCH_SHADER] на контент, пока идёт глитч.
 *
 * RuntimeShader (AGSL) доступен с Android 13 (API 33).
 */
@Composable
fun Modifier.glitchEffect(
    state: GlitchState,
    slices: Int = DefaultSlices,
): Modifier {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return this

    val shader = remember { RuntimeShader(GLITCH_SHADER) }
    if (!state.isGlitching) return this

    return clipToBounds().graphicsLayer {
        shader.setIntUniform("slices", slices)
        shader.setFloatUniform("imageSize", size.width, size.height)
        shader.setFloatUniform("intensity", state.intensity)
        shader.setFloatUniform("realRandom", state.realRandom)

        renderEffect = RenderEffect.createRuntimeShaderEffect(shader, "image").asComposeRenderEffect()
    }
}

private const val DefaultSlices = 70
