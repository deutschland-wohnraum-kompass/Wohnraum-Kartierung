package de.wohnraumkompass.android.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Blue = Color(0xFF1457C5)
private val Navy = Color(0xFF102A56)
private val Pale = Color(0xFFF3F6FC)

private val LightColors = lightColorScheme(
    primary = Blue,
    secondary = Navy,
    background = Pale,
    surface = Color.White
)

@Composable
fun WohnraumKompassTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
