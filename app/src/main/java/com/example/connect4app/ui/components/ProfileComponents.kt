package com.example.connect4app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.connect4app.R

// Test Variables
val profileList: List<Int> = listOf(
    R.drawable.ic_profile_1,
    R.drawable.ic_profile_2,
    R.drawable.ic_profile_3,
    R.drawable.ic_profile_4,
    R.drawable.ic_profile_5,
    R.drawable.ic_profile_6,
    R.drawable.ic_profile_7,
    R.drawable.ic_profile_8
)

// Displays a (2x4) grid of profile icons
// TODO: Add cell highlight for selected icon
@Composable
fun ProfileGrid(profiles: List<Int>) {
    LazyVerticalGrid( // 'Lazy': Only grid cells visible on the screen are rendered
        columns = GridCells.Fixed(4), // grid always have 4 columns regardless for any number of items
        modifier = Modifier
            .padding(8.dp) // ALERT: Order of modifiers matters. Each modifier builds on the result of the last
            .border(width = 4.dp, color = Color.Black), // grid border = 2x Surface border because of adjacent border of cells
        content = {
            items(profiles) { profile -> // iterates through each profile in the list
                Surface( // allows modification to the grid cell
                    modifier = Modifier
                        .aspectRatio(1f)
                        .border(width = 2.dp, color = Color.Black),
                    color = Color.LightGray // Optional, background color
                )
                {
                    Image(
                        painter = painterResource(id = profile),
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        // modifier = Modifier.size(64.dp), // ensures all profile images are 64x64 dp
                        contentScale = ContentScale.Crop // any excess outside of set size is cropped
                        // TODO: Add dynamic resizing of image
                    )
                }
            }
        }
    )
}

// @Preview(showSystemUi = true)
@Composable
fun ShowProfileGrid() {
    // Stores profile icons in a list // TODO: Change to mutableListOf

    ProfileGrid(profiles = profileList)
}

// Displays a text box that accepts user input
@Composable
fun InputField() {
    /* Stores state of 'text' across
        remember() function: Saves the data in the composition
        mutableStateOf(): Set default value to 'empty string'
        When user modifies text inside box, Jetpack Compose triggers a recomposition automatically
     */
    var text by remember { mutableStateOf("") }

    Surface(
        modifier = Modifier
            .border(width = 4.dp, color = Color.Black, shape = RoundedCornerShape(8.dp)),
        shape = RoundedCornerShape(8.dp) // ensures consistent rounding
    )
    {
        // Defaults: color = purple theme, text alignment = left
        TextField(
            value = text,
            onValueChange = { newText -> text = newText }, // update text based on user changes
            placeholder = {
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center // centers the placeholder text
                )
                {
                    Text("<<Name>>", color = Color.Gray, fontSize = 24.sp)
                }
            },
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

// @Preview(showSystemUi = true)
@Composable
fun ShowInputField() {
    InputField()
}




