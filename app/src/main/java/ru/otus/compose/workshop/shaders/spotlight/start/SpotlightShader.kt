package ru.otus.compose.workshop.shaders.spotlight.start

import org.intellij.lang.annotations.Language

/**
 * Task:
 * - Пишем AGSL-шейдер прожектора: раскомментируем шаги по порядку и смотрим, как меняется картинка
 * - Нормализуем координаты пикселя (uv)
 * - Двигаем центр пятна света во времени
 * - Учитываем соотношение сторон, чтобы пятно было круглым
 * - Делаем мягкий край через smoothstep
 * - Затемняем всё вокруг пятна, сохраняя альфу
 * - Бонус: «ночное видение» с двумя пятнами (пример внизу файла)
 */
@Language("AGSL")
const val SPOTLIGHT_SHADER = """
uniform shader content;
uniform float2 resolution;
uniform float time;

half4 main(float2 fragCoord) {
    half4 c = content.eval(fragCoord);

    // Normalize pixel coordinates.
    //float2 uv = fragCoord / resolution;

    // Move the center with time. Try 0.25 for the horizontal travel.
    //float2 center = float2(0.5 + 0.25 * sin(time), 0.5);

    // Correct the aspect ratio before measuring distance.
    //float2 delta = (uv - center) * float2(resolution.x / resolution.y, 1.0);

    // Make a soft edge. Try changing the 0.08 core or 0.35 outer radius.
    //float light = 1.0 - smoothstep(0.08, 0.35, length(delta));

    // Dim RGB while preserving sampled alpha. Try changing the 0.25 brightness floor.
    //float gain = 0.25 + 0.75 * light;
    //c = half4(c.rgb * gain, c.a);

    return c;
}
"""

/* Example with night vision
// Move the center with time. Try 0.25 for the horizontal travel.
float2 center1 = float2(0.3 + 0.25 * sin(time), 0.5);
float2 center2 = float2(0.7 + 0.25 * sin(time), 0.5);

// Correct the aspect ratio before measuring distance.
float2 delta1 = (uv - center1) * float2(resolution.x / resolution.y, 1.0);
float2 delta2 = (uv - center2) * float2(resolution.x / resolution.y, 1.0);

// Make a soft edge. Try changing the 0.08 core or 0.15 outer radius.
float light1 = 1.0 - smoothstep(0.08, 0.15, length(delta1));
float light2 = 1.0 - smoothstep(0.08, 0.15, length(delta2));

// Dim RGB while preserving sampled alpha.
float gain = max(0.75 * light1, 0.75 * light2);
c = half4(c.r * gain * 0.15, c.g * gain, c.b * gain * 0.15, c.a);
*/
