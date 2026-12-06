package com.example.presensikegiatanhimpunan

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.presensikegiatanhimpunan.data.DriverFactory
import com.example.presensikegiatanhimpunan.di.dataModule
import com.example.presensikegiatanhimpunan.di.uiModule
import com.example.presensikegiatanhimpunan.nav.RuteAsisten
import com.example.presensikegiatanhimpunan.nav.RuteBeranda
import com.example.presensikegiatanhimpunan.nav.RuteDetail
import com.example.presensikegiatanhimpunan.nav.RuteForm
import com.example.presensikegiatanhimpunan.nav.RuteProfil
import com.example.presensikegiatanhimpunan.nav.TAB
import com.example.presensikegiatanhimpunan.nav.pindahTab
import com.example.presensikegiatanhimpunan.ui.DaftarScreen
import com.example.presensikegiatanhimpunan.ui.DaftarViewModel
import com.example.presensikegiatanhimpunan.ui.asisten.LayarAsisten
import com.example.presensikegiatanhimpunan.ui.asisten.AsistenViewModel
import com.example.presensikegiatanhimpunan.ui.detail.DetailKegiatanViewModel
import com.example.presensikegiatanhimpunan.ui.detail.LayarDetailKegiatan
import com.example.presensikegiatanhimpunan.ui.form.FormKegiatanScreen
import com.example.presensikegiatanhimpunan.ui.form.FormKegiatanViewModel
import com.example.presensikegiatanhimpunan.ui.profil.LayarProfil
import org.koin.compose.KoinApplication
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module

@Composable
fun App(driverFactory: DriverFactory) {
    KoinApplication(application = {
        modules(module { single { driverFactory } }, dataModule, uiModule)
    }) {
        PresensiApp()
    }
}

@Composable
private fun PresensiApp() {
    MaterialTheme {
        val nav = rememberNavController()
        val entry by nav.currentBackStackEntryAsState()

        Scaffold(
            bottomBar = {
                NavigationBar {
                    TAB.forEach { tab ->
                        NavigationBarItem(
                            selected = entry?.destination?.hasRoute(tab.rute::class) == true,
                            onClick = { pindahTab(nav, tab.rute) },
                            icon = { Icon(tab.ikon, contentDescription = null) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { padding ->
            NavHost(nav, startDestination = RuteBeranda, modifier = Modifier.padding(padding)) {
                composable<RuteBeranda> {
                    DaftarScreen(
                        vm = koinViewModel<DaftarViewModel>(),
                        onTambah = { nav.navigate(RuteForm) },
                        onPilih = { nav.navigate(RuteDetail(it.id)) }
                    )
                }
                composable<RuteAsisten> { LayarAsisten() }
                composable<RuteProfil> { LayarProfil() }
                composable<RuteDetail> { backStackEntry ->
                    val id = backStackEntry.toRoute<RuteDetail>().id
                    val vm = koinViewModel<DetailKegiatanViewModel> { parametersOf(id) }
                    val kegiatan by vm.kegiatan.collectAsState()
                    LayarDetailKegiatan(
                        kegiatan = kegiatan,
                        kembali = { nav.popBackStack() },
                        ubah = { nav.navigate(RuteForm) }
                    )
                }
                composable<RuteForm> {
                    FormKegiatanScreen(
                        vm = koinViewModel<FormKegiatanViewModel>(),
                        asisten = koinViewModel<AsistenViewModel>(),
                        onKembali = { nav.popBackStack() }
                    )
                }
            }
        }
    }
}
