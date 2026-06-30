package com.example.connect4app.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.connect4app.R


// Displays the player name and icon
@Composable
fun PlayerBox(playerName: String, profileIconId: Int, modifier: Modifier) {
    Surface(
        modifier = modifier // uses external modifier
            .padding(8.dp)
            .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(8.dp)),
        shadowElevation = 8.dp,
        shape = RoundedCornerShape(16.dp)
    )
    {
        Row(
            modifier = Modifier
                // Min (fit minimum size requirements of children) ; Max (fit maximum potential height children)
                // IntrinsicSize (Size of child without dynamic content modifiers)
                .height(IntrinsicSize.Min),
                // Allow row width to size dynamically based on size of children
            verticalAlignment = Alignment.CenterVertically // centers all content/children vertically
        )
        {
            Image(
                painter = painterResource(id = profileIconId),
                contentDescription = null,
                modifier = Modifier
                    .size(64.dp) // ensures all profile images are 64x64 dp
                    .aspectRatio(1f)
                    .border(width = 2.dp, color = Color.Black, shape = RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Crop // any excess outside of set size is cropped
            )
            Text(
                text = playerName,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .padding(start = 8.dp, end = 8.dp)
            ) // ensures space between text and image
        }
    }
}

// @Preview(showSystemUi = true)
@Composable
fun ShowPlayerBox() {
    PlayerBox(
        playerName = "Hu Tao",
        profileIconId = R.drawable.ic_profile_1,
        modifier = Modifier // empty modifier
    )
}

// @Preview(showSystemUi = true)
@Composable
fun PlayerBoxes() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        // no free space before start of first child & end of first child (does not include padding)
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    )
    {
        /*
            Alert: Effect of Modifier.weight(1f) on Rows
            The weight modifier affects the distribution of the PlayerBox() between the other PlayerBox()
            It does NOT affect the Row() or children within playerBox()
         */
        PlayerBox(
            playerName = "Hu Tao",
            profileIconId = R.drawable.ic_profile_1,
            modifier = Modifier.weight(1f) // External modification to composable (applied to space PlayerBox occupies within the parent 'Row')
        )
        PlayerBox(
            playerName = "Raiden Shogun",
            profileIconId = R.drawable.ic_profile_5,
            modifier = Modifier.weight(1f)
        )

    }
}

@Composable
fun CurrentTurnOf() {

}

@Composable
fun CurrentDiscColor() {

}


// Creates the standard game board size (6 x 7)
@Composable
fun GameBoard(rows: Int = 6, columns: Int = 7) {
    Column( // TODO: Can be changed to Box?
        modifier = Modifier
            .background(Color.Blue)
            .padding(2.dp),
        verticalArrangement = Arrangement.Center, // layout of children 'cells' (each cell in a column are vertically placed)
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        // Repeats the inner code 'n' times
        // Lambda expression: { parameter(s) passed to -> body (which may use the parameters }
        repeat(rows) { row -> // 'row' represents the current iteration
            Row(
                horizontalArrangement = Arrangement.Center
            ) { // Creates cells for each row
                repeat(columns) { column ->
                    Box( // children can be stacked on top of each other
                        modifier = Modifier
                            .padding(4.dp)
                    ) {
                        EmptyCell()
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyCell() {
        Surface(
            modifier = Modifier.size(32.dp),
            color = Color.White,
            shape = CircleShape,
            shadowElevation = 2.dp,
            // border = BorderStroke(2.dp, Color.Yellow)
        )
        {

        }
}


// @Preview(showBackground = true) // display Composable on a background (light grey)
@Composable
fun ShowGameBoard() {
    Surface { // 'Surface' composable allows various modifiers: shadow, click behaviour
        GameBoard()
    }
}

@Preview(showBackground = true)
@Composable
fun GameProgressStatsBox() {
    RoundBorderSurface {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(18.dp) // adds space between each child
            // horizontalAlignment = Alignment.Start
        )
        {
            StatsText(label = "Number of moves:")
            StatsText(label = "Number of remaining moves: ")
            // TODO: Add IF(gameEnd), THEN print(game outcome)
        }
    }
}

// @Preview(showBackground = true)
// TODO: Remove? Could be used for testing
@Composable
fun MatchButtons() {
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
        GenericButton(label = "Settings", modifier = Modifier, onClickEvent = {})
    }
}

