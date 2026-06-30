package com.example.connect4app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.connect4app.ui.screens.MatchScreen
import com.example.connect4app.ui.screens.MenuScreen
import com.example.connect4app.ui.screens.OnePlayerScreen
import com.example.connect4app.ui.screens.ProfileScreen
import com.example.connect4app.ui.screens.SettingsScreen
import com.example.connect4app.ui.screens.StatisticsScreen
import com.example.connect4app.ui.theme.Connect4AppTheme
import com.example.connect4app.viewmodel.TestViewModel

// Sealed class: Limits class hierarchy - all subclasses must be defined in the same file & within the sealed class
sealed class Destination(val route: String){
    // Defines singleton objects for each screen & a suitable name for the route
    // Screens extends Destination
    // Indentation used to represent back stack tree
    object MenuScreen: Destination("Menu")
    object OnePlayerScreen: Destination("OnePlayer")
        object MatchScreen: Destination("Match")
            object SettingsScreen: Destination("Settings")
    object StatisticsScreen: Destination("Statistics")
    object ProfileScreen: Destination("Profile")

}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Connect4AppTheme {
                /* viewModel<AViewModel>
                    Uses Android built-in function;
                    Lifecycle aware (bound to calling composable; in this case the MainActivity)
                    Retains data even during config changes
                 */
                val viewModel = viewModel<TestViewModel>()

                val navController = rememberNavController() // creates & remembers state of controller
                NavigationAppHost(navController, viewModel) // sets up navigation system
            }
        }
    }
}

@Composable
fun NavigationAppHost (navController: NavHostController, viewModel: TestViewModel) {
    NavHost(
        /*
            manages back stack of screens (uses a stack to store the screens that were traversed;
            when tapping the 'return/back button', it will transition to the previous screen
         */
        navController = navController,
        startDestination = Destination.MenuScreen.route // set starting screen
    )
    { // route =  id for route/screen
        composable(route = Destination.MenuScreen.route){ MenuScreen(navController, viewModel) }
        composable(route = Destination.OnePlayerScreen.route){ OnePlayerScreen(navController, viewModel) }
            composable(route = Destination.MatchScreen.route){ MatchScreen(navController, viewModel) }
                composable(route = Destination.SettingsScreen.route){ SettingsScreen(navController, viewModel) }
        composable(route = Destination.StatisticsScreen.route){ StatisticsScreen(viewModel) }
        composable(route = Destination.ProfileScreen.route){ ProfileScreen(viewModel) }

    }
}