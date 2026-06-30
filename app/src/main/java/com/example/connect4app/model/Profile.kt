package com.example.connect4app.model

import android.graphics.drawable.Icon
import androidx.compose.ui.graphics.Color

// Constructor with Parameters: parameters are automatically saved as class fields
// Class fields with no access modifier keyword are 'public' by default
data class Profile(
    var name: String,
    var profileIcon: Icon
    // var statistics: Statistics
    // Optional (var isAI: Boolean)
)
{
    // Variables (Class Fields) - in addition to constructor parameters

    // Getter & Setter Methods
    /*
        IF (class fields) are 'public'
        Note: These methods can be removed if. Kotlin allows direct access to properties.
            E.g. val profile1 = Profile()
                profile1.name = "Guest"

        IF (class fields) are 'private'
        Fields of the instance cannot be directly accessed using 'profile.name'
        -> getter & setter methods are needed
     */

    /*
    fun getName(): String {
        return name
    }

    fun setName(name: String) {
        this.name = name;
    }
     */
}

