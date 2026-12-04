package com.calyrox.calyx.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CalyxColors = darkColorScheme(
    primary = Color(0xFF91A9FF),
    onPrimary = Color(0xFF101A35),
    secondary = Color(0xFF62D8C2),
    background = Color(0xFF0B1020),
    surface = Color(0xFF111A2D),
    onBackground = Color(0xFFF4F6FF),
    onSurface = Color(0xFFF4F6FF)
)

@Composable
fun CalyxTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CalyxColors,
        content = content
    )
}
