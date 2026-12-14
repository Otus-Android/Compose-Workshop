package ru.otus.compose.workshop.shaders.spotlight.finish

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun Modifier.spotlightEffect(isActive: Boolean): Modifier {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return this

    val shader = remember { RuntimeShader(SPOTLIGHT_SHADER) }
    val time by rememberShaderTime(isRunning = isActive)
    if (!isActive) return this

    return graphicsLayer {
        clip = true
        shader.setFloatUniform("resolution", size.width, size.height)
        shader.setFloatUniform("time", time)
        renderEffect = RenderEffect
            .createRuntimeShaderEffect(shader, "content")
            .asComposeRenderEffect()
    }
}
