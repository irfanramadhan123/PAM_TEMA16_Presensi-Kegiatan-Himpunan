package com.example.presensikegiatanhimpunan.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.presensikegiatanhimpunan.data.SumberKegiatanPalsu
import com.example.presensikegiatanhimpunan.model.Kegiatan
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

// Mengambil kegiatan dari sumber sesuai id dan memantau perubahannya.
class DetailKegiatanViewModel(id: Int, sumber: SumberKegiatanPalsu) : ViewModel() {
    val kegiatan: StateFlow<Kegiatan?> = sumber.daftar
        .map { semua -> semua.find { it.id == id } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}
