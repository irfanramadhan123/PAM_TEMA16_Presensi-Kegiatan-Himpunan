package com.example.presensikegiatanhimpunan.data

import com.example.presensikegiatanhimpunan.db.Draf

class DrafUji : PenyimpanDraf {
    var isi: Draf? = null

    override fun ambil(): Draf? = isi

    override fun simpan(nama: String, deskripsi: String, lokasi: String, tanggal: String) {
        isi = Draf(1, nama, deskripsi, lokasi, tanggal)
    }

    override fun hapus() {
        isi = null
    }
}
