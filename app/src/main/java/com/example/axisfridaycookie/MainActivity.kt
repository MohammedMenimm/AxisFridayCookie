package com.example.axisfridaycookie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.axisfridaycookie.navigation.AppNavHost
import com.example.axisfridaycookie.ui.theme.AxisFridayCookieTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AxisFridayCookieTheme {
                val navController = rememberNavController()
                AppNavHost(navController = navController)
            }
        }
    }
}