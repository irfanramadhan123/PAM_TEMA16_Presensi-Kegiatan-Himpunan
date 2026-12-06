package com.example.presensikegiatanhimpunan.di

import com.example.presensikegiatanhimpunan.ai.AsistenKegiatan
import com.example.presensikegiatanhimpunan.ai.AsistenPalsu
import com.example.presensikegiatanhimpunan.data.DriverFactory
import com.example.presensikegiatanhimpunan.data.KegiatanApi
import com.example.presensikegiatanhimpunan.data.PenyimpanDraf
import com.example.presensikegiatanhimpunan.data.PenyimpanDrafDb
import com.example.presensikegiatanhimpunan.data.SumberKegiatanJaringan
import com.example.presensikegiatanhimpunan.data.SumberKegiatanOffline
import com.example.presensikegiatanhimpunan.data.SumberKegiatanPalsu
import com.example.presensikegiatanhimpunan.data.buatClient
import com.example.presensikegiatanhimpunan.db.PresensiDb
import com.example.presensikegiatanhimpunan.ui.DaftarViewModel
import com.example.presensikegiatanhimpunan.ui.asisten.AsistenViewModel
import com.example.presensikegiatanhimpunan.ui.detail.DetailKegiatanViewModel
import com.example.presensikegiatanhimpunan.ui.form.FormKegiatanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

// DriverFactory berbeda di tiap platform, jadi didaftarkan dari App lewat modul tersendiri.
val dataModule = module {
    single { buatClient() }
    single { KegiatanApi(get()) }
    single { PresensiDb(get<DriverFactory>().createDriver()) }
    single { SumberKegiatanPalsu() }
    single { SumberKegiatanOffline(get(), get()) }
    single { SumberKegiatanJaringan(get()) }
    single<PenyimpanDraf> { PenyimpanDrafDb(get<PresensiDb>().drafQueries) }
    single<AsistenKegiatan> { AsistenPalsu() }
}

val uiModule = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormKegiatanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailKegiatanViewModel(id, get()) }
}
