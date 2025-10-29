package com.example.axisfridaycookie.utils

object ImageCache {
    private val cache = mutableMapOf<String, androidx.compose.ui.graphics.ImageBitmap>()

    fun get(url: String): androidx.compose.ui.graphics.ImageBitmap? = cache[url]
    fun put(url: String, bitmap: androidx.compose.ui.graphics.ImageBitmap) {
        cache[url] = bitmap
    }
}
