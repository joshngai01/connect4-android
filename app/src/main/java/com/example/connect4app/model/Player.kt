package com.example.connect4app.model

import android.graphics.drawable.Icon
import androidx.compose.ui.graphics.Color

// Constructor with Parameters: 'Profile' class fields can be passed to 'Player'
data class Player(
    var name: String = "Guest", // Add default values ('Guest' user)
    var profileIcon: Icon,
    var discColor: Color
)
{
    // Additional Class Fields

    // Methods
}
