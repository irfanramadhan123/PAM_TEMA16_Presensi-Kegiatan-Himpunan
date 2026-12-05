package com.example.presensikegiatanhimpunan.data

import kotlinx.serialization.Serializable

@Serializable
data class KegiatanDto(
    val id: Int,
    val nama: String,
    val deskripsi: String? = null,
    val lokasi: String,
    val tanggal: String,
    val status: String,
)

@Serializable
data class KegiatanBaruDto(
    val nama: String,
    val lokasi: String,
    val tanggal: String,
)
