package com.example.axisfridaycookie.model
import com.google.gson.annotations.SerializedName

data class Kaka(
    @SerializedName("Kaka")
    val name: String,

    @SerializedName("Scores")
    val scores: List<Any>,

    @SerializedName("URL")
    val imageUrl: String,

    @SerializedName("Week")
    val week: Int,

    @SerializedName("Year")
    val year: Int
)
