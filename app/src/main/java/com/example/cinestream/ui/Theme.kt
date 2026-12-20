package com.example.cinestream.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val Ink = Color(0xFF120E1A)
val Plum = Color(0xFF1D1729)
val Saffron = Color(0xFFFFB238)
val Mist = Color(0xFFB9B3C7)

private val Scheme = darkColorScheme(
    background = Ink,
    surface = Plum,
    primary = Saffron,
    onPrimary = Ink,
    onBackground = Color(0xFFF4F1FA),
    onSurface = Color(0xFFF4F1FA)
)

@Composable
fun CineTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}
