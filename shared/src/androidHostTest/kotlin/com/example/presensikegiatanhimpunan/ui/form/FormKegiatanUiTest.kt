package com.example.presensikegiatanhimpunan.ui.form

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.example.presensikegiatanhimpunan.ai.AsistenPalsu
import com.example.presensikegiatanhimpunan.data.DrafUji
import com.example.presensikegiatanhimpunan.data.KegiatanApi
import com.example.presensikegiatanhimpunan.data.SumberKegiatanJaringan
import com.example.presensikegiatanhimpunan.ui.asisten.AsistenViewModel
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respondOk
import kotlin.test.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
@OptIn(ExperimentalTestApi::class)
class FormKegiatanUiTest {

    @Test
    fun simpanAktifSetelahFormDiisi() = runComposeUiTest {
        val sumber = SumberKegiatanJaringan(KegiatanApi(HttpClient(MockEngine { respondOk() })))
        val vm = FormKegiatanViewModel(sumber, DrafUji())
        setContent {
            FormKegiatanScreen(vm, AsistenViewModel(AsistenPalsu()), onKembali = {})
        }

        onNodeWithText("Simpan").assertIsNotEnabled()

        onNodeWithText("Nama").performTextInput("Rapat Akbar")
        onNodeWithText("Lokasi").performTextInput("Aula ITERA")
        onNodeWithText("Tanggal (YYYY-MM-DD)").performTextInput("2026-11-20")

        onNodeWithText("Simpan").assertIsEnabled()
    }
}
