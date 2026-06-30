package com.example.connect4app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.connect4app.Destination
import com.example.connect4app.ui.components.GameBoard
import com.example.connect4app.ui.components.GameProgressStatsBox
import com.example.connect4app.ui.components.GenericButton
import com.example.connect4app.ui.components.H1
import com.example.connect4app.ui.components.PlayerBoxes
import com.example.connect4app.viewmodel.TestViewModel

@Composable
fun MatchScreen(navHostController: NavHostController, viewModel: TestViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        PlayerBoxes()
        H1(label = "<<Player's Turn>>", fontSize = 32.sp)
        // DiscMarker (implement later)
        Spacer(modifier = Modifier.height(36.dp))
        GameBoard()
        GameProgressStatsBox()

        // Match Buttons
        Column(
            modifier = Modifier
                .padding(4.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp), // Arrangement (main axis of the composable)
            // horizontalAlignment = Alignment.CenterHorizontally // Alignment (cross axis of the composable)
        )
        {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                // no free space before start of first child & end of first child (does not include padding)
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            )
            {   // onClickEvent = {} (pass empty behaviour)
                GenericButton(label = "Undo", modifier = Modifier.weight(1f), onClickEvent = {})
                GenericButton(label = "Reset", modifier = Modifier.weight(1f), onClickEvent = {})
            }
            // TODO: Fix 'Settings' button size
            GenericButton(label = "Settings", modifier = Modifier) {
                navHostController.navigate(Destination.SettingsScreen.route)

            }
        }
    }
}