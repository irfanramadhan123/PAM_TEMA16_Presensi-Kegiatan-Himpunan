package com.example.presensikegiatanhimpunan.ui.form

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormKegiatanUiStateTest {

    @Test
    fun formKosongTidakBisaDisimpan() {
        val state = FormKegiatanUiState()   // Arrange
        val hasil = state.bisaSimpan         // Act
        assertFalse(hasil)                   // Assert
    }

    @Test
    fun namaHanyaSpasiTidakBisaDisimpan() {
        val state = FormKegiatanUiState(nama = "   ", lokasi = "Aula ITERA", tanggal = "2026-11-20")
        val hasil = state.bisaSimpan
        assertFalse(hasil)
    }

    @Test
    fun namaLokasiTanggalTerisiBisaDisimpan() {
        val state = FormKegiatanUiState(nama = "Rapat Akbar", lokasi = "Aula ITERA", tanggal = "2026-11-20")
        val hasil = state.bisaSimpan
        assertTrue(hasil)
    }

    @Test
    fun sedangMenyimpanTidakBisaDisimpanLagi() {
        val state = FormKegiatanUiState(
            nama = "Rapat Akbar",
            lokasi = "Aula ITERA",
            tanggal = "2026-11-20",
            sedangMenyimpan = true
        )
        val hasil = state.bisaSimpan
        assertFalse(hasil)
    }
}
