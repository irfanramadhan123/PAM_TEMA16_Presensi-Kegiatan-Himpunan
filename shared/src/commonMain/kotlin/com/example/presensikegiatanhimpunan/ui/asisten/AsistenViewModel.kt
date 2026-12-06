package com.example.presensikegiatanhimpunan.ui.asisten

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.presensikegiatanhimpunan.ai.AsistenKegiatan
import com.example.presensikegiatanhimpunan.ai.SaranKegiatan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AsistenUiState {
    data object Kosong : AsistenUiState
    data object Memuat : AsistenUiState
    data class Saran(val saran: SaranKegiatan) : AsistenUiState
    data class Gagal(val pesan: String) : AsistenUiState
}

class AsistenViewModel(private val asisten: AsistenKegiatan) : ViewModel() {
    private val _ui = MutableStateFlow<AsistenUiState>(AsistenUiState.Kosong)
    val ui: StateFlow<AsistenUiState> = _ui.asStateFlow()

    fun minta(isi: String) {
        _ui.value = AsistenUiState.Memuat
        viewModelScope.launch {
            _ui.value = asisten.sarankan(isi).fold(
                onSuccess = { AsistenUiState.Saran(it) },
                onFailure = { AsistenUiState.Gagal("Saran AI belum tersedia, isi manual saja") }
            )
        }
    }
}
