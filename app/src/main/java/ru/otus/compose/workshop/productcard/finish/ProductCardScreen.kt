package ru.otus.compose.workshop.productcard.finish

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun ProductCardScreen() {
    Surface {
        var selectedImage by rememberSaveable { mutableIntStateOf(0) }
        var selectedColor by rememberSaveable { mutableIntStateOf(0) }
        var selectedSize by rememberSaveable { mutableIntStateOf(2) }
        var isLiked by rememberSaveable { mutableStateOf(false) }

        ProductCard(
            modifier = Modifier
                .systemBarsPadding()
                .fillMaxSize(),
            state = ProductCardStateCreator.create(selectedImage, selectedColor, selectedSize, isLiked),
            onColorClicked = { newColor ->
                selectedColor = newColor
                selectedImage = newColor
            },
            onSizeClicked = { newSize ->
                selectedSize = newSize
            },
            onLiked = { newIsLiked ->
                isLiked = !newIsLiked
            }
        )
    }
}
