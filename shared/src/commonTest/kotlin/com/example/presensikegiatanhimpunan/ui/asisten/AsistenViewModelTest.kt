package com.example.presensikegiatanhimpunan.ui.asisten

import com.example.presensikegiatanhimpunan.ai.AsistenKegiatan
import com.example.presensikegiatanhimpunan.ai.AsistenPalsu
import com.example.presensikegiatanhimpunan.ai.SaranKegiatan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AsistenGagal : AsistenKegiatan {
    override suspend fun sarankan(isi: String): Result<SaranKegiatan> =
        Result.failure(Exception("gagal"))
}

@OptIn(ExperimentalCoroutinesApi::class)
class AsistenViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun aturMain() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun resetMain() {
        Dispatchers.resetMain()
    }

    @Test
    fun awalnyaKosong() {
        val vm = AsistenViewModel(AsistenPalsu())
        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }

    @Test
    fun asistenBerhasilMenampilkanSaran() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenPalsu())
        vm.minta("rapat pengurus besok sore di Labtek 3")
        assertEquals(AsistenUiState.Memuat, vm.ui.value)
        advanceUntilIdle()
        val hasil = vm.ui.value
        assertTrue(hasil is AsistenUiState.Saran)
        assertEquals("Rapat", hasil.saran.jenis)
    }

    @Test
    fun asistenGagalMenampilkanPesan() = runTest(dispatcher) {
        val vm = AsistenViewModel(AsistenGagal())
        vm.minta("apa saja")
        advanceUntilIdle()
        assertEquals(AsistenUiState.Gagal("Saran AI belum tersedia, isi manual saja"), vm.ui.value)
    }
}
