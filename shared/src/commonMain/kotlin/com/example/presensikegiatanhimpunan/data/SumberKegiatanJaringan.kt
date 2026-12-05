package com.example.presensikegiatanhimpunan.data

import com.example.presensikegiatanhimpunan.model.Kegiatan
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class SumberKegiatanJaringan(private val api: KegiatanApi) : Sumber<Kegiatan> {
    suspend fun semua() = api.semua().map { it.keKegiatan() }
    override suspend fun ambil(id: Int) = api.ambil(id).keKegiatan()
    override fun pantau(id: Int): Flow<Kegiatan> = flow { emit(ambil(id)) }
    suspend fun kirim(baru: Kegiatan) =
        api.kirim(KegiatanBaruDto(baru.nama, baru.lokasi, baru.tanggal)).keKegiatan()
}
