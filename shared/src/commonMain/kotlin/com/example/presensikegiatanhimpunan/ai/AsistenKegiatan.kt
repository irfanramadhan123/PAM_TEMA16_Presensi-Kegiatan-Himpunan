package com.example.presensikegiatanhimpunan.ai

import kotlinx.coroutines.delay

data class SaranKegiatan(val jenis: String, val lokasi: String, val status: String)

interface AsistenKegiatan {
    suspend fun sarankan(isi: String): Result<SaranKegiatan>
}

// Versi palsu, dipakai sampai asisten sungguhan siap.
class AsistenPalsu : AsistenKegiatan {
    override suspend fun sarankan(isi: String): Result<SaranKegiatan> {
        delay(1000)
        return Result.success(SaranKegiatan("Rapat", "Labtek 3", "Dijadwalkan"))
    }
}
