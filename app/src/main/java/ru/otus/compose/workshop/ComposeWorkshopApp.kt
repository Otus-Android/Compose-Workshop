package ru.otus.compose.workshop

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import ru.otus.compose.workshop.shaders.glitch.finish.GlitchScreen as GlitchFinish
import ru.otus.compose.workshop.shaders.glitch.start.GlitchScreen as GlitchStart
import ru.otus.compose.workshop.productcard.finish.ProductCardScreen as ProductCardFinish
import ru.otus.compose.workshop.productcard.start.ProductCardScreen as ProductCardStart
import ru.otus.compose.workshop.shaders.spotlight.finish.SpotlightScreen as SpotlightFinish
import ru.otus.compose.workshop.shaders.spotlight.start.SpotlightScreen as SpotlightStart

@Composable
fun ComposeWorkshopApp() {
    var example by rememberSaveable { mutableStateOf<WorkshopExample?>(null) }

    BackHandler(enabled = example != null) { example = null }

    when (example) {
        null -> ExerciseLauncher(onSelect = { example = it })
        WorkshopExample.ProductCardStart -> ProductCardStart()
        WorkshopExample.ProductCardFinish -> ProductCardFinish()
        WorkshopExample.SpotlightStart -> SpotlightStart()
        WorkshopExample.SpotlightFinish -> SpotlightFinish()
        WorkshopExample.GlitchStart -> GlitchStart()
        WorkshopExample.GlitchFinish -> GlitchFinish()
    }
}
