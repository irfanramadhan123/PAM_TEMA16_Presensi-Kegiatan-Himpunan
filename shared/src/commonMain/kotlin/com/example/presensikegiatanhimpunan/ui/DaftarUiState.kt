package com.example.presensikegiatanhimpunan.ui

import com.example.presensikegiatanhimpunan.model.Kegiatan

sealed interface DaftarUiState {
    data object Memuat : DaftarUiState
    data class Berhasil(val kegiatan: List<Kegiatan>) : DaftarUiState
    data object Kosong : DaftarUiState
    data class Gagal(val pesan: String) : DaftarUiState
}
