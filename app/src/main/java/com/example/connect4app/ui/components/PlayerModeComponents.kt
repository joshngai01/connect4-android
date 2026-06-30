package com.example.connect4app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// Displays the three grid size options
// @Preview(showSystemUi = true)
@Composable
fun GridSizeButtons() {
    Column(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth(0.50f),
        verticalArrangement = Arrangement.spacedBy(8.dp), // Arrangement (main axis of the composable)
        horizontalAlignment = Alignment.CenterHorizontally // Alignment (cross axis of the composable)
    ) {
        GenericButton(label = "Standard (6 x 7)", modifier = Modifier, onClickEvent = {})
        GenericButton(label = "Small (5 x 6)", modifier = Modifier, onClickEvent = {})
        GenericButton(label = "Large (7 x 8)", modifier = Modifier, onClickEvent = {})
    }
}

// Creates the rectangular button that displays a colored circle
// @Preview(showSystemUi = true)
@Composable
fun DiscColorButton(color: Color) {
    Button( // Square button
        onClick = { /* Handle click */ },
        modifier = Modifier
            .size(100.dp),
        shape = RectangleShape,
        border = BorderStroke(4.dp, Color.Black),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White) // overrides default purple theme background color
    )
    {
        Canvas(modifier = Modifier.fillMaxSize())
        {
            drawCircle(color = color)
        }
    }
}

// Displays the two disc color options
// @Preview(showSystemUi = true)
@Composable
fun DiscColorOptions() {
    Surface(
        // TODO: More modifiers
    )
    {
        Row (
            modifier = Modifier
                .fillMaxWidth(0.75f)
                .padding(5.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        )
        {
            DiscColorButton(color = Color.Red)
            DiscColorButton(color = Color.Yellow)
        }
    }
}



// Displays the 2-Player screen
@Composable
fun TwoPlayerScreen() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Spacer(modifier = Modifier.height(18.dp))
        H1(label = "2-Player")
        Spacer(modifier = Modifier.height(36.dp))

        // TODO: Add LazyRow for profile selection

        SelectText(label = "Select a Grid Size")
        GridSizeButtons()
        Spacer(modifier = Modifier.height(18.dp))

        SelectText(label = "Select a Disc Color")
        DiscColorOptions()
        Spacer(modifier = Modifier.height(18.dp))

        GenericButton(label = "Start", modifier = Modifier, onClickEvent = {})
    }
}