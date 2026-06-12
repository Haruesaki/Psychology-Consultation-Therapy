package com.example.psikolog.data.remote

import com.example.psikolog.model.Psikolog
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("daftar_psikolog.json")
    suspend fun getPsikolog(@Query("t") timestamp: Long = System.currentTimeMillis()): List<Psikolog>
}