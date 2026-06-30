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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.connect4app.Destination
import com.example.connect4app.ui.components.GenericButton
import com.example.connect4app.ui.components.H1
import com.example.connect4app.ui.components.MenuButtonList
import com.example.connect4app.viewmodel.TestViewModel

@Composable
fun MenuScreen(navHostController: NavHostController, viewmodel: TestViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(18.dp))
        H1(label = "Connect4")
        Spacer(modifier = Modifier.height(96.dp))

        // Menu Buttons
        Column(
            modifier = Modifier
                .padding(4.dp)
                .fillMaxWidth(0.50f),
            verticalArrangement = Arrangement.spacedBy(8.dp), // Arrangement (main axis of the composable)
            horizontalAlignment = Alignment.CenterHorizontally // Alignment (cross axis of the composable)
        ) {
            GenericButton(label = "1-Player", modifier = Modifier) {
                navHostController.navigate(Destination.OnePlayerScreen.route)
            }
            GenericButton(label = "2-Player", modifier = Modifier, onClickEvent = {})
            GenericButton(label = "Statistics", modifier = Modifier) {
                navHostController.navigate(Destination.StatisticsScreen.route)
            }
            GenericButton(label = "Profile", modifier = Modifier) {
                navHostController.navigate(Destination.ProfileScreen.route)

            }

        }
    }
}

//@Preview(showSystemUi = true)
//@Composable
//fun ShowMenuScreen() {
//    MenuScreen()
//}