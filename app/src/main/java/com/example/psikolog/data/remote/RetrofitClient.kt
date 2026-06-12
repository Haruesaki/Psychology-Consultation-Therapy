package com.example.psikolog.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // URL untuk Gist Daftar Psikolog
    const val BASE_URL_PSIKOLOG = "https://gist.githubusercontent.com/Haruesaki/7cc5b12ef3b343a8e02be2d8183b5112/raw/"

    // URL untuk Gist Chat (Disiapkan untuk endpoint chat nanti)
    const val BASE_URL_CHAT = "https://gist.githubusercontent.com/Haruesaki/89aad5b930e72b1fa6d1b183dc588072/raw/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_PSIKOLOG) // Default menggunakan URL Psikolog
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}