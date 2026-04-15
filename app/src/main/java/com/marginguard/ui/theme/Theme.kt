package com.marginguard.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = MdThemeLightPrimary,
    secondary = MdThemeLightSecondary,
    background = MdThemeLightBackground,
    surface = MdThemeLightSurface
)

private val DarkColors = darkColorScheme()

@Composable
fun MarginGuardTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
