package com.example.axisfridaycookie

import android.app.Application
import com.example.axisfridaycookie.model.RetrofitInstance
import com.example.axisfridaycookie.repository.KakaRepository

class MyApplication : Application() {
    val kakaRepository by lazy {
        KakaRepository(api = RetrofitInstance.api, context = this)
    }
}
