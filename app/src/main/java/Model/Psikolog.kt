package com.example.test.Model
import androidx.annotation.DrawableRes
import com.google.gson.annotations.SerializedName

data class Psikolog(
    @SerializedName("nama")
    val nama: String,

    @SerializedName("deskripsi")
    val deskripsi: String,

    @SerializedName("harga")
    val harga: Int,

    @SerializedName("image_url")
    val imageUrl: String
)

