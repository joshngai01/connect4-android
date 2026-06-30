package com.example.connect4app.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Background color can be changed for dark mode
// @Preview
@Composable
fun Background() {
    Surface(
        modifier = Modifier
            .fillMaxSize(),
        color = Color.White
    )
    { // Child composable

    }
}

@Composable
fun H1(label: String, fontSize: TextUnit = 64.sp) { // default text size
    Text(
        text = label,
        modifier = Modifier
            .padding(2.dp),
        fontSize = fontSize,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace
    )
}

@Preview(showSystemUi = true)
@Composable
fun ShowH1() {
    H1(label = "H1")
}

// Displays each game performance statistic for a profile
@Composable
fun StatsText(label: String) { // TODO: Add 'Int' parameter in
    Text(
        text = label,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold
    )
}

@Preview(showBackground = true)
@Composable
fun ShowStatsText() {
    StatsText(label = "Test String")
}

@Composable
fun SelectText(label: String, fontSize: TextUnit = 24.sp) { // default text size
    Text(
        text = label,
        modifier = Modifier
            .padding(2.dp),
        fontSize = fontSize,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        textDecoration = TextDecoration.Underline
    )
}

// ALERT: Always make onClickEvent() the last parameter to allow for trailing lambda use for setting navigation of screens
@Composable
fun GenericButton(label: String, modifier: Modifier, onClickEvent: () -> Unit) { // 'Unit' corresponds to 'void'
    Button(
        modifier = modifier
            .padding(4.dp)
            .fillMaxWidth()
            .height(48.dp), // limit height to default height of a button
        onClick = onClickEvent
    ) {
        Text(text = label)
    }
}

@Preview
@Composable
fun ShowGenericButton() {
    GenericButton(label = "Test", onClickEvent = { /*TODO*/ }, modifier = Modifier)
}

// Changes the current profile displayed (used in UserProfileScreen & StatisticsScreen)
@Preview(showBackground = true)
@Composable
fun ProfileSlider() { // TODO: Change to LazyRow (allow profile to be changed by swiping horizontally)
    Surface(
        modifier = Modifier
            .padding(8.dp)
            .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(8.dp)),
        // shadowElevation = 8.dp,
        shape = RoundedCornerShape(8.dp)
        /*
            roundedCorner for surface (in addition to border):
            ensures proper clipping of contents & visual consistency of applied modifiers
         */
    )
    {
        Box(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        )
        {
            Text(
                text = "<<Profile Name>>",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

// Parameter: allows composable functions to passed as children
// Applies a rounded border with shadow to a composable
@Composable
fun RoundBorderSurface(content: @Composable () -> Unit) {
    Surface(
        modifier = Modifier
            .padding(8.dp)
            .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(8.dp)),
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(16.dp)
        /*
            roundedCorner for surface (in addition to border):
            ensures proper clipping of contents & visual consistency of applied modifiers
         */
    )
    {
        content() // indicates where to insert child composable
    }
}

// Tests if the RoundBorderSurface() works
@Preview(showBackground = true)
@Composable
fun ShowRoundBorderSurface() {
    RoundBorderSurface {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        )
        {
            Text("1st child")
            Text("2nd child")
        }
    }
}
