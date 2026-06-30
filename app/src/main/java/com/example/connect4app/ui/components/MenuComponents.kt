package com.example.connect4app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp




// Displays the buttons used to navigate to other screens
// TODO: Possibly remove (no longer used)
@Preview(showSystemUi = true)
@Composable
fun MenuButtonList() {
    Column(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth(0.50f),
        verticalArrangement = Arrangement.spacedBy(8.dp), // Arrangement (main axis of the composable)
        horizontalAlignment = Alignment.CenterHorizontally // Alignment (cross axis of the composable)
    ) {
        GenericButton(label = "1-Player", modifier = Modifier, onClickEvent = {})
        GenericButton(label = "2-Player", modifier = Modifier, onClickEvent = {})
        GenericButton(label = "Statistics", modifier = Modifier, onClickEvent = {})
        GenericButton(label = "Profile", modifier = Modifier, onClickEvent = {})

    }
}



