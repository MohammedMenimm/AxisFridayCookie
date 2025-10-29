package com.example.axisfridaycookie.navigation

import YearListScreen
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.axisfridaycookie.repository.KakaRepository
import com.example.axisfridaycookie.viewModel.KakaViewModel
import com.example.axisfridaycookie.viewModel.KakaViewModelFactory
import com.example.axisfridaycookie.screens.WeekListScreen
import com.example.axisfridaycookie.screens.EnjoyScreen
import com.example.axisfridaycookie.screens.IntroScreen
import com.example.axisfridaycookie.screens.KakaScreen
import com.example.axisfridaycookie.screens.SplashScreen

val LocalKakaRepository = staticCompositionLocalOf<KakaRepository> {
    error("No KakaRepository provided")
}

@Composable
fun AppNavHost(navController: NavHostController) {
    val repository = LocalKakaRepository.current

    val factory = KakaViewModelFactory(repository)
    val kakaViewModel: KakaViewModel = viewModel(factory = factory)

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
            YearListScreen(viewModel = kakaViewModel) { selectedYear ->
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
                viewModel = kakaViewModel,
                navController,
                onWeekSelected = { week ->
                    navController.navigate("kaka/$year/$week")
                }
            )
        }

        composable(
            "kaka/{year}/{week}",
            arguments = listOf(
                navArgument("year") { type = NavType.IntType },
                navArgument("week") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val week = backStackEntry.arguments?.getInt("week") ?: 1
            KakaScreen(viewModel = kakaViewModel, week = week, navController = navController)
        }
    }
}
