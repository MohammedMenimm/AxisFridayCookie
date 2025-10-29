package com.example.axisfridaycookie.repository

import android.content.Context
import com.example.axisfridaycookie.model.FredagskakanApi
import com.example.axisfridaycookie.model.Kaka
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class KakaRepository(private val api: FredagskakanApi, private val context: Context) {
    private val gson = Gson()
    suspend fun getKakasForYear(year: Int): Map<Int, Kaka> {
        val cached = loadYearKakas(year)
        if (cached != null) return cached

        val kakorList = api.getKakasForYear(year)
        val weekMap = mutableMapOf<Int, Kaka>()
        kakorList.forEach { weekMap[it.week] = it }

        saveYearKakas(year, weekMap)
        return weekMap
    }

    suspend fun getAllYears(): List<Int> {
        val allKakor = api.getAllKakor()
        return allKakor.map { it.year }.distinct()
    }

    private fun saveYearKakas(year: Int, weekMap: Map<Int, Kaka>) {
        val prefs = context.getSharedPreferences("kaka_cache", Context.MODE_PRIVATE)
        prefs.edit().putString("year_$year", gson.toJson(weekMap)).apply()
    }

    fun loadYearKakas(year: Int): Map<Int, Kaka>? {
        val prefs = context.getSharedPreferences("kaka_cache", Context.MODE_PRIVATE)
        val json = prefs.getString("year_$year", null) ?: return null
        val type = object : TypeToken<Map<Int, Kaka>>() {}.type
        return gson.fromJson(json, type)
    }
}
