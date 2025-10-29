package com.example.axisfridaycookie.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.axisfridaycookie.R
import com.example.axisfridaycookie.viewModel.KakaViewModel
import com.example.axisfridaycookie.utils.weekTrivia
import com.example.axisfridaycookie.utils.ImageCache
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import loadImageBitmapFromUrl

@Composable
fun KakaScreen(
    viewModel: KakaViewModel,
    week: Int,
    navController: NavController
) {
    val weekMap by viewModel.weekKakas.observeAsState(initial = emptyMap())
    val kaka = weekMap[week]

    var imageBitmap by remember { mutableStateOf<ImageBitmap?>(null) }
    var weekInfo by remember { mutableStateOf("") }

    LaunchedEffect(kaka) {
        if (kaka != null) {
            coroutineScope {

                val imageDeferred = async {
                    ImageCache.get(kaka.imageUrl) ?: loadImageBitmapFromUrl(kaka.imageUrl)?.also {
                        ImageCache.put(kaka.imageUrl, it)
                    }
                }

                val infoDeferred = async {
                    weekTrivia[week] ?: ""
                }

                imageBitmap = imageDeferred.await()
                weekInfo = infoDeferred.await()
            }
        }
    }

    if (kaka == null || imageBitmap == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color.Black)
        }
        return
    }

    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        color = Color.White
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .clip(CircleShape)
                    .clickable { navController.popBackStack() }
                    .background(Color.White)
                    .padding(8.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.Black,
                    modifier = Modifier.size(32.dp)
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 40.dp),
                contentAlignment = Alignment.Center
            ) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .shadow(8.dp, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "🍪 " + stringResource(R.string.cookie_of_week) + " 🍪",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            color = Color.Black
                        )

                        Text(
                            text = stringResource(R.string.year_week_format, kaka.year, kaka.week),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Medium,
                            textAlign = TextAlign.Center,
                            color = Color.DarkGray
                        )

                        Text(
                            text = kaka.name,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            color = Color.Black
                        )

                        Crossfade(targetState = imageBitmap) { img ->
                            Image(
                                bitmap = img!!,
                                contentDescription = kaka.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(250.dp)
                                    .padding(horizontal = 8.dp)
                                    .clip(RoundedCornerShape(12.dp))
                            )
                        }

                        if (weekInfo.isNotEmpty()) {
                            Text(
                                text = weekInfo,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                color = Color.DarkGray,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
