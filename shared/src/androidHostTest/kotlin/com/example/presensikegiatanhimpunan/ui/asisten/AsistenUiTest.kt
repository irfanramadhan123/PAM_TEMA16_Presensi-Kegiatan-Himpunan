package com.example.presensikegiatanhimpunan.ui.asisten

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.example.presensikegiatanhimpunan.data.DrafUji
import com.example.presensikegiatanhimpunan.data.KegiatanApi
import com.example.presensikegiatanhimpunan.data.SumberKegiatanJaringan
import com.example.presensikegiatanhimpunan.ui.form.FormKegiatanScreen
import com.example.presensikegiatanhimpunan.ui.form.FormKegiatanViewModel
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
class AsistenUiTest {

    @Test
    fun saranGagalMenampilkanPesanIsiManual() = runComposeUiTest {
        val sumber = SumberKegiatanJaringan(KegiatanApi(HttpClient(MockEngine { respondOk() })))
        val vm = FormKegiatanViewModel(sumber, DrafUji())
        setContent {
            FormKegiatanScreen(vm, AsistenViewModel(AsistenGagal()), onKembali = {})
        }

        onNodeWithText("Minta saran AI").performClick()
        waitForIdle()

        onNodeWithText("Saran AI belum tersedia, isi manual saja").assertIsDisplayed()
    }
}
