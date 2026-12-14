package ru.otus.compose.workshop

import android.os.Build
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ExerciseLauncher(onSelect: (WorkshopExample) -> Unit) {
    val shadersSupported = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "Compose Workshop",
                style = MaterialTheme.typography.headlineMedium,
            )
            Text(
                text = "Start: live coding. Finish: working example.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp),
            )
            ExerciseCard(
                number = 1,
                title = "Product card",
                subtitle = "Animations",
                preview = R.drawable.sweater_blue,
                start = WorkshopExample.ProductCardStart,
                finish = WorkshopExample.ProductCardFinish,
                onSelect = onSelect,
            )
            ExerciseCard(
                number = 2,
                title = "Spotlight",
                subtitle = if (shadersSupported) "AGSL shader" else "AGSL shader · needs Android 13+",
                preview = R.drawable.sweater_yellow,
                start = WorkshopExample.SpotlightStart,
                finish = WorkshopExample.SpotlightFinish,
                onSelect = onSelect,
            )
            ExerciseCard(
                number = 3,
                title = "Glitch",
                subtitle = if (shadersSupported) "AGSL shader" else "AGSL shader · needs Android 13+",
                preview = R.drawable.sweater_red,
                start = WorkshopExample.GlitchStart,
                finish = WorkshopExample.GlitchFinish,
                onSelect = onSelect,
            )
        }
    }
}

@Composable
private fun ExerciseCard(
    number: Int,
    title: String,
    subtitle: String,
    @DrawableRes preview: Int,
    start: WorkshopExample,
    finish: WorkshopExample,
    onSelect: (WorkshopExample) -> Unit,
) {
    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Image(
                painter = painterResource(preview),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(96.dp, 128.dp)
                    .clip(RoundedCornerShape(14.dp)),
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(128.dp),
            ) {
                Text(
                    text = "Exercise $number",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(top = 2.dp),
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(modifier = Modifier.weight(1f))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = { onSelect(start) },
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .semantics { contentDescription = "$title: Start" },
                    ) {
                        Text("Start")
                    }
                    Button(
                        onClick = { onSelect(finish) },
                        contentPadding = PaddingValues(0.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .semantics { contentDescription = "$title: Finish" },
                    ) {
                        Text("Finish")
                    }
                }
            }
        }
    }
}

@Preview
@Composable
private fun ExerciseLauncherPreview() {
    MaterialTheme {
        ExerciseLauncher(onSelect = { })
    }
}
