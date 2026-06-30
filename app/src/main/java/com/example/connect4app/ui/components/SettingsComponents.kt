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


// TODO: Remove? Use for testing?
@Preview(showSystemUi = true)
@Composable
fun SettingsButtonList() {
    Column(
        modifier = Modifier
            .padding(4.dp)
            .fillMaxWidth(0.75f),
        verticalArrangement = Arrangement.spacedBy(8.dp), // Arrangement (main axis of the composable)
        horizontalAlignment = Alignment.CenterHorizontally // Alignment (cross axis of the composable)
    ) {
        GenericButton(label = "Change Game Settings", modifier = Modifier, onClickEvent = {})
        GenericButton(label = "Return to Menu", modifier = Modifier, onClickEvent = {})
        //TODO: Add IF
        GenericButton(label = "Play Again", modifier = Modifier, onClickEvent = {}) // Assumption: Apply same game settings

    }
}
