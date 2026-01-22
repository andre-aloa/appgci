package com.corregedoria.processos.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*

@Composable
fun AppNavigation() {
    val nav = rememberNavController()

    NavHost(nav, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onAdd = { nav.navigate("add") },
                onList = { nav.navigate("list") }
            )
        }
        composable("add") { AddProcessScreen { nav.popBackStack() } }
        composable("list") { ListScreen() }
    }
}