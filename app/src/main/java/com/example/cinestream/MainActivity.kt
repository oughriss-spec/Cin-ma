package com.example.cinestream

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.cinestream.ui.CineTheme
import com.example.cinestream.ui.DetailScreen
import com.example.cinestream.ui.HomeScreen
import com.example.cinestream.ui.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CineTheme { App() } }
    }
}

@Composable
private fun App() {
    val nav = rememberNavController()
    val vm: HomeViewModel = viewModel()

    NavHost(navController = nav, startDestination = "home") {
        composable("home") {
            HomeScreen(vm) { movie -> nav.navigate("detail/${movie.id}") }
        }
        composable(
            "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { entry ->
            DetailScreen(vm, entry.arguments!!.getInt("id")) { nav.popBackStack() }
        }
    }
}
