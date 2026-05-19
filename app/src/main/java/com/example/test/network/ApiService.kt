package com.example.test.network
import com.example.test.Model.Psikolog
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface ApiService {
    @GET("daftar_psikolog.json")
    suspend fun getPsikolog(@Query("t") timestamp: Long = System.currentTimeMillis()): List<Psikolog>
}
