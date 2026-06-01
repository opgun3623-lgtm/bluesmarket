package com.bluesmarket.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = SolarAmber,
    secondary = SolarGold,
    background = OceanNavy,
    surface = SurfaceContainer,
    onPrimary = OceanNavy,
    onSecondary = OceanNavy,
    onBackground = OnSurfaceText,
    onSurface = OnSurfaceText,
)

@Composable
fun BluesMarketTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        content = content
    )
}
