package ru.otus.compose.workshop.shaders.spotlight.start

import android.graphics.RenderEffect
import android.graphics.RuntimeShader
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asComposeRenderEffect
import androidx.compose.ui.graphics.graphicsLayer

/**
 * Task:
 * - Подключаем шейдер к экрану через graphicsLayer + RenderEffect.createRuntimeShaderEffect
 * - Передаём в шейдер uniform-ы: размер слоя (resolution) и время (time)
 * - Эффект работает только пока включена кнопка в тулбаре
 *
 * RuntimeShader (AGSL) доступен с Android 13 (API 33).
 */
@Composable
fun Modifier.spotlightEffect(isActive: Boolean): Modifier {
    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) return this

    val shader = remember { RuntimeShader(SPOTLIGHT_SHADER) }
    val time by rememberShaderTime(isRunning = isActive)
    var result = this

    // Attach only while the spotlight button is active.
//    result = if (isActive) {
//        result.graphicsLayer {
//            clip = true
//            // Pass the uniforms. The values are read here, so every frame redraws only this layer.
//            shader.setFloatUniform("resolution", size.width, size.height)
//            shader.setFloatUniform("time", time)
//            // "content" is the name of the `uniform shader` that receives the layer content.
//            renderEffect = RenderEffect
//                .createRuntimeShaderEffect(shader, "content")
//                .asComposeRenderEffect()
//        }
//    } else {
//        result
//    }

    return result
}
