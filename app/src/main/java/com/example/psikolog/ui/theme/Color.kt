package com.example.psikolog.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

// Global Design System Colors
val DeepBlack = Color(0xFF000000)
val DarkGray = Color(0xFF121212)
val CardGray = Color(0xFF1E1E1E)
val CyanAccent = Color(0xFF00E5FF)
val BlueAccent = Color(0xFF2979FF)

// Gradient for Buttons and Active States
val PrimaryGradient = Brush.horizontalGradient(
    colors = listOf(CyanAccent, BlueAccent)
)

// Legacy Colors (if needed for compatibility)
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)
val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)
