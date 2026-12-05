package com.example.presensikegiatanhimpunan.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import com.example.presensikegiatanhimpunan.db.KegiatanEntity
import com.example.presensikegiatanhimpunan.db.PresensiDb
import com.example.presensikegiatanhimpunan.model.Kegiatan
import com.example.presensikegiatanhimpunan.model.StatusKegiatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

fun KegiatanEntity.keKegiatan() = Kegiatan(
    id = id.toInt(),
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

class SumberKegiatanOffline(private val db: PresensiDb, private val api: KegiatanApi) {

    fun pantauSemua(): Flow<List<Kegiatan>> =
        db.kegiatanQueries.semua()
            .asFlow()
            .mapToList(Dispatchers.Default)
            .map { it.map { e -> e.keKegiatan() } }

    suspend fun segarkan() {
        val dariServer = api.semua()
        db.transaction {
            db.kegiatanQueries.hapusSemua()
            dariServer.forEach {
                db.kegiatanQueries.simpan(
                    it.id.toLong(), it.nama, it.deskripsi, it.lokasi, it.tanggal, it.status
                )
            }
        }
    }
}
