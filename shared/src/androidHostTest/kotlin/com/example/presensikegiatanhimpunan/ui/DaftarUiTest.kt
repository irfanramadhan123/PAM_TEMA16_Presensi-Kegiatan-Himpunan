package com.example.presensikegiatanhimpunan.ui

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import com.example.presensikegiatanhimpunan.model.Kegiatan
import kotlin.test.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
@OptIn(ExperimentalTestApi::class)
class DaftarUiTest {

    @Test
    fun daftarMenampilkanNamaSemuaKegiatan() = runComposeUiTest {
        val kegiatan = listOf(
            Kegiatan(1, "Rapat Akbar", null, "Aula ITERA", "2026-11-20"),
            Kegiatan(2, "Seminar Karier", "Bersama alumni", "GKU 1", "2026-11-25")
        )
        setContent { DaftarKegiatan(kegiatan) }

        onNodeWithText("Rapat Akbar").assertIsDisplayed()
        onNodeWithText("Seminar Karier").assertIsDisplayed()
    }
}
