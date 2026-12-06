package com.example.presensikegiatanhimpunan.di

import com.example.presensikegiatanhimpunan.ai.AsistenKegiatan
import com.example.presensikegiatanhimpunan.data.DrafUji
import com.example.presensikegiatanhimpunan.data.KegiatanApi
import com.example.presensikegiatanhimpunan.data.PenyimpanDraf
import com.example.presensikegiatanhimpunan.data.SumberKegiatanJaringan
import com.example.presensikegiatanhimpunan.data.SumberKegiatanPalsu
import com.example.presensikegiatanhimpunan.ui.asisten.AsistenGagal
import com.example.presensikegiatanhimpunan.ui.asisten.AsistenUiState
import com.example.presensikegiatanhimpunan.ui.asisten.AsistenViewModel
import com.example.presensikegiatanhimpunan.ui.form.FormKegiatanViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respondOk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.dsl.module
import org.koin.test.KoinTest
import org.koin.test.get
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse

// Modul uji menggantikan dataModule: tanpa database, tanpa jaringan sungguhan.
val modulUji = module {
    single { SumberKegiatanPalsu() }
    single<AsistenKegiatan> { AsistenGagal() }
    single<PenyimpanDraf> { DrafUji() }
    single { SumberKegiatanJaringan(KegiatanApi(HttpClient(MockEngine { respondOk() }))) }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ModulAplikasiTest : KoinTest {

    @BeforeTest
    fun mulai() {
        Dispatchers.setMain(StandardTestDispatcher())
        startKoin { modules(uiModule, modulUji) }
    }

    @AfterTest
    fun selesai() {
        stopKoin()
        Dispatchers.resetMain()
    }

    @Test
    fun formViewModelDirakitKoin() {
        val vm = get<FormKegiatanViewModel>()
        assertFalse(vm.uiState.value.bisaSimpan)
    }

    @Test
    fun asistenViewModelDirakitKoin() {
        val vm = get<AsistenViewModel>()
        assertEquals(AsistenUiState.Kosong, vm.ui.value)
    }
}
