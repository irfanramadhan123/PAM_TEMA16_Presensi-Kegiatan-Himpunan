package com.example.presensikegiatanhimpunan.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.presensikegiatanhimpunan.data.SumberKegiatanOffline
import com.example.presensikegiatanhimpunan.model.Kegiatan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DaftarViewModel(private val sumber: SumberKegiatanOffline) : ViewModel() {
    val kegiatan: StateFlow<List<Kegiatan>> = sumber.pantauSemua()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _pesan = MutableStateFlow<String?>(null)
    val pesan: StateFlow<String?> = _pesan.asStateFlow()

    private val _menyegarkan = MutableStateFlow(false)
    val menyegarkan: StateFlow<Boolean> = _menyegarkan.asStateFlow()

    init { muat() }

    fun muat() {
        viewModelScope.launch {
            _menyegarkan.value = true
            try {
                sumber.segarkan()
                _pesan.value = null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _pesan.value = "Offline. Menampilkan data terakhir."
            } finally {
                _menyegarkan.value = false
            }
        }
    }
}
