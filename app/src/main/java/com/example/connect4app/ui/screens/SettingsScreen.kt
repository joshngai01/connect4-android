package com.example.connect4app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.connect4app.Destination
import com.example.connect4app.ui.components.GenericButton
import com.example.connect4app.ui.components.H1
import com.example.connect4app.ui.components.SettingsButtonList
import com.example.connect4app.viewmodel.TestViewModel

@Composable
fun SettingsScreen(navHostController: NavHostController, viewModel: TestViewModel) {
    // TODO: boolean (isOnePlayer or playerMode, where 0 = one player and 1 = two player)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Spacer(modifier = Modifier.height(18.dp))
        H1(label = "Settings")
        Spacer(modifier = Modifier.height(96.dp))

        // SettingsButtonList
        Column(
            modifier = Modifier
                .padding(4.dp)
                .fillMaxWidth(0.75f),
            verticalArrangement = Arrangement.spacedBy(8.dp), // Arrangement (main axis of the composable)
            horizontalAlignment = Alignment.CenterHorizontally // Alignment (cross axis of the composable)
        ) {
            GenericButton(label = "Change Game Settings", modifier = Modifier) {
                navHostController.navigate(Destination.OnePlayerScreen.route)
            }
            GenericButton(label = "Return to Menu", modifier = Modifier) {
                navHostController.navigate(Destination.MenuScreen.route)
            }

            //TODO: IF matchEnd, display 'Play Again' button
            GenericButton(label = "Play Again", modifier = Modifier, onClickEvent = {}) // Assumption: Apply same game settings

        }
    }
}