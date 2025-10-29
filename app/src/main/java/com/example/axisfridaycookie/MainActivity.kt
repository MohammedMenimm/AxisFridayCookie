package com.example.axisfridaycookie

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.rememberNavController
import com.example.axisfridaycookie.navigation.AppNavHost
import com.example.axisfridaycookie.navigation.LocalKakaRepository
import com.example.axisfridaycookie.ui.theme.AxisFridayCookieTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = (application as MyApplication).kakaRepository

        setContent {
            AxisFridayCookieTheme {
                val navController = rememberNavController()
                CompositionLocalProvider(LocalKakaRepository provides repository) {
                    AppNavHost(navController = navController)
                }
            }
        }
    }
}
