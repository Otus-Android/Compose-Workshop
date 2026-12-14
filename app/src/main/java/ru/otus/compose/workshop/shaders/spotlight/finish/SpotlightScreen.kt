package ru.otus.compose.workshop.shaders.spotlight.finish

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ru.otus.compose.workshop.R
import ru.otus.compose.workshop.shaders.common.EffectButton
import ru.otus.compose.workshop.shaders.common.ShaderProductScreen

@Composable
fun SpotlightScreen(startActive: Boolean = true) {
    var isActive by rememberSaveable { mutableStateOf(startActive) }

    ShaderProductScreen(
        effect = Modifier.spotlightEffect(isActive),
        topBarActions = {
            EffectButton(
                icon = R.drawable.ic_spotlight,
                contentDescription = "Spotlight",
                isActive = isActive,
                onClick = { isActive = !isActive },
            )
        },
    )
}

@Preview
@Composable
private fun SpotlightScreenPreview() {
    SpotlightScreen()
}
