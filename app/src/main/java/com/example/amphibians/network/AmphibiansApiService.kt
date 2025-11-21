package com.example.amphibians.network

import com.example.amphibians.model.Amphibian
import retrofit2.http.GET

interface AmphibiansApiService {
    @GET("com/example/amphibians")
    suspend fun getAmphibians(): List<Amphibian>
}