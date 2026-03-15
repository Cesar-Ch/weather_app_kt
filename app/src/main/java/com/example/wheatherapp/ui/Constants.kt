package com.example.wheatherapp.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush

val OverlayGradient = Brush.verticalGradient(
    colors = listOf(
        Color.Black.copy(alpha = 0.15f),
        Color.Black.copy(alpha = 0.45f)
    )
)
val CardBackground = Color(0x55FFFFFF)
val TextWhite = Color.White
val TextSoftGray = Color(0xFFE2E8F0)
val BorderColor = Color(0xAAFFFFFF)