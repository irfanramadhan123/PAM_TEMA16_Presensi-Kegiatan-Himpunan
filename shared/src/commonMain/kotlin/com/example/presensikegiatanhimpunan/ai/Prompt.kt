package com.example.presensikegiatanhimpunan.ai

// Prompt versi 1
fun susunPrompt(deskripsi: String) = buildString {
    // peran
    appendLine("Kamu membantu pengurus himpunan mahasiswa ITERA mencatat kegiatan.")
    // konteks
    appendLine("Jenis kegiatan: " + JENIS.joinToString())
    appendLine("Lokasi: " + LOKASI.joinToString())
    appendLine("Status: " + STATUS.joinToString())
    appendLine("Pilih Tidak disebut bila lokasi tidak ditulis.")
    // format
    appendLine("Jawab hanya dengan JSON sesuai skema.")
    // contoh
    appendLine("Contoh: rapat pengurus besok sore di Labtek 3 berarti")
    appendLine("jenis Rapat, lokasi Labtek 3, status Dijadwalkan.")
    append("Deskripsi pelapor: $deskripsi")
}
