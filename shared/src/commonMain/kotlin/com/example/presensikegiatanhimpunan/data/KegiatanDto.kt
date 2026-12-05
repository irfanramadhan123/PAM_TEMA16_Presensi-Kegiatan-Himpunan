package com.example.presensikegiatanhimpunan.data

import com.example.presensikegiatanhimpunan.model.Kegiatan
import com.example.presensikegiatanhimpunan.model.StatusKegiatan
import kotlinx.serialization.Serializable

@Serializable
data class KegiatanDto(
    val id: Int,
    val nama: String,
    val deskripsi: String? = null,
    val lokasi: String,
    val tanggal: String,
    val status: String = "Dijadwalkan",
)

@Serializable
data class KegiatanBaruDto(
    val nama: String,
    val lokasi: String,
    val tanggal: String,
)

fun KegiatanDto.keKegiatan() = Kegiatan(
    id = id,
    nama = nama,
    deskripsi = deskripsi,
    lokasi = lokasi,
    tanggal = tanggal,
    status = when (status) {
        "Berlangsung" -> StatusKegiatan.Berlangsung
        "Selesai" -> StatusKegiatan.Selesai
        else -> StatusKegiatan.Dijadwalkan
    }
)
