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
import androidx.compose.ui.unit.sp
import com.example.connect4app.ui.components.GenericButton
import com.example.connect4app.ui.components.H1
import com.example.connect4app.ui.components.InputField
import com.example.connect4app.ui.components.ProfileGrid
import com.example.connect4app.ui.components.ProfileSlider
import com.example.connect4app.ui.components.SelectText
import com.example.connect4app.ui.components.profileList
import com.example.connect4app.viewmodel.TestViewModel

@Composable
fun ProfileScreen(viewmodel: TestViewModel) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally

    )
    {
        Spacer(modifier = Modifier.height(6.dp))
        H1(label = "Profile", fontSize = 48.sp)
        ProfileSlider()

        Spacer(modifier = Modifier.height(6.dp))
        SelectText(label = "Change Profile Name")
        InputField()

        Spacer(modifier = Modifier.height(6.dp))
        SelectText(label = "Change Profile Icon")
        ProfileGrid(profiles = profileList)

        Spacer(modifier = Modifier.height(18.dp))
        GenericButton(label = "Update", modifier = Modifier, onClickEvent = {})
    }
}