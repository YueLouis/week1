package com.example.portfoliotin

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

object Routes {
    const val HOME = "home"
    const val ABOUT = "about"
    const val PROJECTS = "projects"
}

@Composable
fun AppNavHost() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.HOME) {
        composable(Routes.HOME) { HomeScreen(
            onAbout = { nav.navigate(Routes.ABOUT) },
            onProjects = { nav.navigate(Routes.PROJECTS) }
        ) }
        composable(Routes.ABOUT)    { AboutScreen() }
        composable(Routes.PROJECTS) { ProjectsScreen() }
    }
}
