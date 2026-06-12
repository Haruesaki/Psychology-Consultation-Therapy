package com.example.psikolog.data.repository

import com.example.psikolog.data.remote.RetrofitClient
import com.example.psikolog.model.Psikolog

class PsikologRepository {
    suspend fun getPsikolog(): List<Psikolog> {
        // Mengambil data dari API dengan timestamp agar menghindari cache respons lama
        return RetrofitClient.instance.getPsikolog(System.currentTimeMillis())
    }
}