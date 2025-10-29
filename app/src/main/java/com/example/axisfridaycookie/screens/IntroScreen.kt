package com.example.axisfridaycookie.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.axisfridaycookie.R

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun IntroScreen(navController: NavHostController) {
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) { visible = true }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        AnimatedVisibility(
            visible = visible,
            enter = slideInHorizontally(initialOffsetX = { 1000 }, animationSpec = tween(600)) + fadeIn(),
            exit = slideOutHorizontally(targetOffsetX = { -1000 }, animationSpec = tween(600)) + fadeOut()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {
                Text(stringResource(R.string.intro_title), fontSize = 28.sp, fontWeight = FontWeight.Bold,)
                Spacer(Modifier.height(16.dp))
                Text(
                    stringResource(R.string.intro_description_1),
                    fontSize = 18.sp, textAlign = TextAlign.Center, fontFamily = FontFamily.SansSerif
                )
                Spacer(Modifier.height(32.dp))
                Text(
                    stringResource(R.string.intro_description_2),
                    fontSize = 18.sp, textAlign = TextAlign.Center, fontFamily = FontFamily.SansSerif
                )
                Spacer(Modifier.height(32.dp))

                Button(onClick = {
                    navController.navigate("enjoy") {
                        popUpTo("intro") { inclusive = true }
                    }
                },  colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF000000),
                    contentColor = Color.White
                ) ) {
                    Text(stringResource(R.string.next))
                }
            }
        }
    }
}