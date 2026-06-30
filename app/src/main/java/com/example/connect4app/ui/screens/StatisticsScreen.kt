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
import androidx.compose.ui.unit.sp
import com.example.connect4app.ui.components.H1
import com.example.connect4app.ui.components.ProfileSlider
import com.example.connect4app.ui.components.StatsBox
import com.example.connect4app.viewmodel.TestViewModel

// @Preview(showSystemUi = true)
@Composable
fun StatisticsScreen(viewmodel: TestViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Spacer(modifier = Modifier.height(18.dp))
        H1(label = "Statistics", fontSize = 48.sp)
        Spacer(modifier = Modifier.height(18.dp))
        ProfileSlider()
        Spacer(modifier = Modifier.height(24.dp))
        StatsBox()
    }
}