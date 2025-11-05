package com.example.axisfridaycookie.navigation

import YearListScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.axisfridaycookie.screens.*

@Composable
fun AppNavHost(navController: NavHostController) {

    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("intro") {
            IntroScreen(navController)
        }

        composable("enjoy") {
            EnjoyScreen(navController)
        }

        composable("year_list") {
            YearListScreen { selectedYear ->
                navController.navigate("week_list/$selectedYear")
            }
        }

        composable(
            "week_list/{year}",
            arguments = listOf(navArgument("year") { type = NavType.IntType })
        ) { backStackEntry ->
            val year = backStackEntry.arguments?.getInt("year") ?: 2024
            WeekListScreen(
                year = year,
                navController = navController
            ) { week ->
                navController.navigate("kaka/$year/$week")
            }
        }

        composable(
            "kaka/{year}/{week}",
            arguments = listOf(
                navArgument("year") { type = NavType.IntType },
                navArgument("week") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val week = backStackEntry.arguments?.getInt("week") ?: 1
            KakaScreen(
                week = week,
                navController = navController
            )
        }
    }
}
