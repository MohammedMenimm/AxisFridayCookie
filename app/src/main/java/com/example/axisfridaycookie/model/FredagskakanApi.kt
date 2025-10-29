package com.example.axisfridaycookie.model
import retrofit2.http.GET
import retrofit2.http.Path

interface FredagskakanApi {
    @GET("getkaka/{year}")
    suspend fun getKakasForYear(
        @Path("year") year: Int
    ): List<Kaka>

    @GET("getkaka")
    suspend fun getAllKakor(): List<Kaka>
}
