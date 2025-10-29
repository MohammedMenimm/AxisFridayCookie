package com.example.axisfridaycookie.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    val api: FredagskakanApi by lazy {
        Retrofit.Builder()
            .baseUrl("https://api.fredagskakan.se/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FredagskakanApi::class.java)
    }
}