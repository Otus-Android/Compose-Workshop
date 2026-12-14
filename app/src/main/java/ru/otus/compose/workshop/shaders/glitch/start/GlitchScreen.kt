package ru.otus.compose.workshop.shaders.glitch.start

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.otus.compose.workshop.R
import ru.otus.compose.workshop.shaders.common.EffectButton
import ru.otus.compose.workshop.shaders.common.ShaderProductScreen

@Composable
fun GlitchScreen(glitchOnStart: Boolean = false) {
    val glitch = rememberGlitchState(glitchOnStart)

    ShaderProductScreen(
        effect = Modifier.glitchEffect(glitch),
        topBarActions = {
            EffectButton(
                icon = R.drawable.ic_glitch,
                contentDescription = "Glitch",
                isActive = glitch.isGlitching,
                onClick = glitch::glitch,
            )
        },
    )
}

@Preview
@Composable
private fun GlitchScreenPreview() {
    GlitchScreen()
}
