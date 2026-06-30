package com.example.connect4app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.connect4app.Destination
import com.example.connect4app.ui.components.DiscColorOptions
import com.example.connect4app.ui.components.GenericButton
import com.example.connect4app.ui.components.GridSizeButtons
import com.example.connect4app.ui.components.MenuButtonList
import com.example.connect4app.ui.components.SelectText
import com.example.connect4app.ui.components.H1
import com.example.connect4app.viewmodel.TestViewModel

// Displays the 1-Player screen
@Composable
fun OnePlayerScreen(navHostController: NavHostController, viewmodel: TestViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Spacer(modifier = Modifier.height(18.dp))
        H1(label = "1-Player")
        Spacer(modifier = Modifier.height(36.dp))

        SelectText(label = "Select a Grid Size")
        GridSizeButtons()
        Spacer(modifier = Modifier.height(18.dp))

        SelectText(label = "Select a Disc Color")
        DiscColorOptions()
        Spacer(modifier = Modifier.height(18.dp))

        GenericButton(label = "Start", modifier = Modifier) {
            navHostController.navigate(Destination.MatchScreen.route)

        }
    }
}