package com.example.axisfridaycookie.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.axisfridaycookie.R
import com.example.axisfridaycookie.viewModel.KakaViewModel
import com.example.axisfridaycookie.utils.ImageCache
import loadImageBitmapFromUrl

@Composable
fun WeekListScreen(
    year: Int,
    viewModel: KakaViewModel,
    navController: NavController,
    onWeekSelected: (Int) -> Unit
) {
    val weekMap by viewModel.weekKakas.observeAsState(initial = emptyMap())
    var weeksLoaded by remember { mutableStateOf(false) }

    LaunchedEffect(year) {
        viewModel.selectYear(year)
    }

    LaunchedEffect(weekMap) {
        weeksLoaded = weekMap.isNotEmpty()
    }

    if (!weeksLoaded) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                CircularProgressIndicator(color = Color.Black)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = stringResource(R.string.loading), fontSize = 16.sp)
            }
        }
        return
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {

            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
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

            Text(
                text = stringResource(R.string.title_select_week, year),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(Alignment.Center),
                textAlign = TextAlign.Center
            )
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(top = 0.dp, bottom = 32.dp)
        ) {
            items(weekMap.keys.sorted()) { week ->
                val kaka = weekMap[week]!!
                var imageBitmap by remember { mutableStateOf(ImageCache.get(kaka.imageUrl)) }

                LaunchedEffect(kaka.imageUrl) {
                    if (imageBitmap == null) {
                        loadImageBitmapFromUrl(kaka.imageUrl)?.let { bitmap ->
                            ImageCache.put(kaka.imageUrl, bitmap)
                            imageBitmap = bitmap
                        }
                    }
                }

                var lastClickTime by remember { mutableStateOf(0L) }
                val clickDelay = 300L

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .padding(start = 14.dp, end = 14.dp,top = 10.dp)
                        .shadow(6.dp, RoundedCornerShape(10.dp))
                        .clickable {
                            val now = System.currentTimeMillis()
                            if (now - lastClickTime > clickDelay) {
                                lastClickTime = now
                                onWeekSelected(week)
                            }
                        },
                    shape = RoundedCornerShape(10.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val hasImage = true

                        if (hasImage) {
                            Image(
                                painter = painterResource(id = R.drawable.axis),
                                contentDescription = "Week Icon",
                                modifier = Modifier.size(50.dp)
                            )
                        } else {
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .background(Color.Gray, RoundedCornerShape(8.dp))
                            )
                        }

                        Text(
                            text = stringResource(R.string.week_label, week),
                            fontSize = 22.sp
                        )
                    }
                }
            }
        }
    }
}
