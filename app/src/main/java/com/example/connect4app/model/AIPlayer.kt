package com.example.connect4app.model

import androidx.compose.ui.graphics.Color

data class AIPlayer(
    val name: String = "AI", // unmodifiable name (val)
    var discColor: Color
    // Optional (var isAI: Boolean)
)
