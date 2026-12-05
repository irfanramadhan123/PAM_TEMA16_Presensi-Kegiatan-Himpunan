package com.example.presensikegiatanhimpunan.data

import com.example.presensikegiatanhimpunan.db.Draf
import com.example.presensikegiatanhimpunan.db.DrafQueries

// Draf dibungkus interface supaya ViewModel bisa diuji tanpa database.
interface PenyimpanDraf {
    fun ambil(): Draf?
    fun simpan(nama: String, deskripsi: String, lokasi: String, tanggal: String)
    fun hapus()
}

class PenyimpanDrafDb(private val q: DrafQueries) : PenyimpanDraf {
    override fun ambil(): Draf? = q.ambilDraf().executeAsOneOrNull()

    override fun simpan(nama: String, deskripsi: String, lokasi: String, tanggal: String) {
        q.simpanDraf(nama, deskripsi, lokasi, tanggal)
    }

    override fun hapus() {
        q.hapusDraf()
    }
}
