package com.example.solar_system_encyclopedia.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80,
    // You might want to define other colors like background, surface, onPrimary etc.
    // for a complete dark theme experience. For example:
    // background = Color(0xFF121212), // A common dark theme background
    // surface = Color(0xFF1E1E1E),    // A slightly lighter surface for cards, etc.
    // onPrimary = Color.Black,       // Text/icon color on primary color
    // onSecondary = Color.Black,     // Text/icon color on secondary color
    // onTertiary = Color.Black,
    // onBackground = Color.White,    // Text/icon color on background
    // onSurface = Color.White        // Text/icon color on surface
)

@Composable
fun Theme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}