package com.example.test.repository
import com.example.test.network.RetrofitClient
import com.example.test.Model.Psikolog


class PsikologRepository {
    suspend fun getPsikolog(): List<Psikolog> {
        // Mengambil data dari API dengan timestamp agar tidak cache
        return RetrofitClient.instance.getPsikolog(System.currentTimeMillis())
    }
}

