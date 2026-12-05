package com.example.presensikegiatanhimpunan.ui.form

import com.example.presensikegiatanhimpunan.data.DrafUji
import com.example.presensikegiatanhimpunan.data.KegiatanApi
import com.example.presensikegiatanhimpunan.data.SumberKegiatanJaringan
import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.MockEngineConfig
import io.ktor.client.engine.mock.respond
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpMethod
import io.ktor.http.headersOf
import io.ktor.serialization.kotlinx.json.json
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
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class FormKegiatanViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeTest
    fun aturMain() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterTest
    fun resetMain() {
        Dispatchers.resetMain()
    }

    // Server palsu: menghitung berapa kali POST dikirim.
    private var jumlahKirim = 0

    private fun buatSumber(): SumberKegiatanJaringan {
        // Engine memakai dispatcher test supaya advanceUntilIdle ikut menunggu request.
        val engine = MockEngine(MockEngineConfig().apply {
            dispatcher = this@FormKegiatanViewModelTest.dispatcher
            addHandler { req ->
                if (req.method == HttpMethod.Post) jumlahKirim++
                respond(
                    """{"id":99,"nama":"Rapat Akbar","lokasi":"Aula ITERA","tanggal":"2026-11-20"}""",
                    headers = headersOf(HttpHeaders.ContentType, "application/json")
                )
            }
        })
        val client = HttpClient(engine) { install(ContentNegotiation) { json() } }
        return SumberKegiatanJaringan(KegiatanApi(client))
    }

    private fun isiFormValid(vm: FormKegiatanViewModel) {
        vm.ubahNama("Rapat Akbar")
        vm.ubahDeskripsi("Rapat seluruh anggota")
        vm.ubahLokasi("Aula ITERA")
        vm.ubahTanggal("2026-11-20")
    }

    @Test
    fun bisaSimpanFalseSaatFormKosong() = runTest {
        val vm = FormKegiatanViewModel(buatSumber(), DrafUji())

        val state = vm.uiState.value

        assertEquals("", state.nama)
        assertEquals("", state.deskripsi)
        assertEquals("", state.lokasi)
        assertEquals("", state.tanggal)
        assertFalse(state.bisaSimpan)
    }

    @Test
    fun ubahNamaMemotongTeksKe60Karakter() = runTest {
        val vm = FormKegiatanViewModel(buatSumber(), DrafUji())
        val teksPanjang = "A".repeat(80)

        vm.ubahNama(teksPanjang)

        assertEquals(60, vm.uiState.value.nama.length)
        assertEquals("A".repeat(60), vm.uiState.value.nama)
    }

    @Test
    fun simpanSaatTidakValidTidakMengirim() = runTest {
        val vm = FormKegiatanViewModel(buatSumber(), DrafUji())

        vm.simpan()
        advanceUntilIdle()

        assertEquals(0, jumlahKirim)
        assertFalse(vm.uiState.value.sedangMenyimpan)
        assertNull(vm.uiState.value.pesan)
    }

    @Test
    fun simpanValidMengirimDanMengosongkanForm() = runTest {
        val vm = FormKegiatanViewModel(buatSumber(), DrafUji())
        isiFormValid(vm)
        assertTrue(vm.uiState.value.bisaSimpan)

        vm.simpan()
        advanceUntilIdle()

        assertEquals(1, jumlahKirim)
        val state = vm.uiState.value
        assertEquals("", state.nama)
        assertEquals("", state.deskripsi)
        assertEquals("", state.lokasi)
        assertEquals("", state.tanggal)
        assertFalse(state.sedangMenyimpan)
        assertEquals("Kegiatan terkirim", state.pesan)
    }

    @Test
    fun simpanDuaKaliBerturutTurutHanyaMengirimSatu() = runTest {
        val vm = FormKegiatanViewModel(buatSumber(), DrafUji())
        isiFormValid(vm)

        vm.simpan()
        vm.simpan()
        advanceUntilIdle()

        assertEquals(1, jumlahKirim)
    }
}
