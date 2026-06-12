package com.example.psikolog.model

import com.google.gson.annotations.SerializedName

data class Psikolog(
    @SerializedName("nama")
    val nama: String,

    @SerializedName("nickname")
    val nickname: String,

    @SerializedName("deskripsi")
    val deskripsi: String,

    @SerializedName("poto_profil")
    val potoProfil: String,

    @SerializedName("poto_postingan")
    val potoPostingan: String,

    @SerializedName("deskripsi_postingan")
    val deskripsiPostingan: String
)