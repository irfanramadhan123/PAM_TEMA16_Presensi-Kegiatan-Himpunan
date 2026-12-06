# Tema 16. Presensi Kegiatan Himpunan

## Identitas Kelompok

| No. | Nama Anggota                | NIM       | Jabatan |
| --- | --------------------------- | --------- | ------- |
| 1   | Muhammad Irfan Ramadhan     | 124140159 | Ketua   |
| 2   | Muhammad Arfa Raditya       | 124140015 | Anggota |
| 3   | Jeremi Pison Efrat Sianturi | 124140195 | Anggota |

## Riwayat Perubahan Minggu Ini (Modul 2)

| Nama | File | Perubahan |
| --- | --- | --- |
| Muhammad Arfa Raditya | `model/Kegiatan.kt`, `Presensi.kt`, `StatusKegiatan.kt` | Membuat model data kegiatan, presensi, dan status. |
| Muhammad Irfan Ramadhan | `data/Sumber.kt`, `SumberKegiatanPalsu.kt` | Membuat kontrak `Sumber<T>` dan sumber data kegiatan palsu. |
| Jeremi Pison Efrat Sianturi | `gradle/libs.versions.toml`, `shared/build.gradle.kts`, `SumberKegiatanPalsuTest.kt`, `README.md` | Menambah dependensi Coroutines, unit test `ambil()` dan `pantau()`, serta dokumentasi. |

## Ringkasan Modul 2

- `Kegiatan` menyimpan `id`, `nama`, `deskripsi`, `lokasi`, `tanggal`, dan `status`.
- `StatusKegiatan` memiliki tiga status: `Dijadwalkan`, `Berlangsung`, `Selesai`.
- `Sumber<T>` menyediakan `suspend fun ambil(id)` untuk mengambil satu data dan `fun pantau(id): Flow<T>` untuk memantau perubahan data.
- `SumberKegiatanPalsu` menggunakan `delay()` untuk mensimulasikan proses asynchronous.
- `pantau()` mengirim status berurutan melalui `emit()`: `Dijadwalkan` -> `Berlangsung` -> `Selesai`.
- Pengujian menggunakan `runTest`, `kotlin.test`, dan virtual time sehingga tidak menunggu `delay()` secara nyata.

## Riwayat Perubahan Minggu Ini (Modul 3)

| Nama | File | Perubahan |
| --- | --- | --- |
| Muhammad Irfan Ramadhan (124140159) | `ui/DaftarKegiatan.kt` | Membuat daftar kegiatan dengan `LazyColumn` dan sorting tanggal. |
| Muhammad Arfa Raditya (124140015) | `ui/KartuKegiatan.kt`, `ui/LabelStatusKegiatan.kt` | Membuat kartu kegiatan dan label status. |
| Jeremi Pison Efrat Sianturi (124140195) | `ui/LayarUtama.kt`, `App.kt`, `gradle/libs.versions.toml`, `shared/build.gradle.kts`, `README.md` | Menyatukan layar utama, integrasi data, `FloatingActionButton`, dependensi ikon, dan dokumentasi. |

## Ringkasan Modul 3

- `LayarUtama` memakai `Scaffold` untuk menampilkan judul "Presensi Kegiatan Himpunan", keterangan jumlah kegiatan, daftar kegiatan, dan `FloatingActionButton` tambah kegiatan.
- `App` mengisi layar dengan 12 data dari `SumberKegiatanPalsu.semua()` tanpa data tempelan.
- `DaftarKegiatan` menampilkan data dengan `LazyColumn` dan mengurutkannya berdasarkan tanggal secara menurun.
- `KartuKegiatan` menampilkan detail kegiatan dan `LabelStatusKegiatan` menampilkan status `Dijadwalkan`, `Berlangsung`, atau `Selesai`.
- Build `:androidApp:assembleDebug` dan pengujian `SumberKegiatanPalsuTest` berhasil.

## Riwayat Perubahan Minggu Ini (Modul 5)

| Nama | File | Perubahan |
| --- | --- | --- |
| Jeremi Pison Efrat Sianturi (124140195) | `nav/Rute.kt`, `nav/Tab.kt`, `nav/PindahTab.kt`, `App.kt`, `gradle/libs.versions.toml` | Menambah Navigation Compose, lima rute bertipe, `NavHost`, dan menu bawah. |
| Muhammad Arfa Raditya (124140015) | `ui/detail/DetailKegiatanViewModel.kt` | ViewModel detail yang memuat datanya sendiri dari `id`. |
| Muhammad Irfan Ramadhan (124140159) | `ui/detail/LayarDetailKegiatan.kt`, `README.md` | Mengisi layar detail kegiatan dan dokumentasi modul 5. |

## Peta Navigasi (Modul 5)

```mermaid
flowchart TD
    subgraph NavigationBar
        B[RuteBeranda<br/>Daftar kegiatan]
        A[RuteAsisten<br/>Fitur AI, minggu 9]
        P[RuteProfil<br/>Profil dan pengaturan]
    end
    B -- ketuk kartu --> D["RuteDetail(id)<br/>Detail satu kegiatan"]
    B -- tombol + --> F[RuteForm<br/>Tambah kegiatan]
    D -- ubah --> F
```

- Rute bertipe ada di `nav/Rute.kt`; detail membawa `id` kegiatan, bukan objeknya.
- Pindah tab memakai `pindahTab()` (`nav/PindahTab.kt`) dengan `popUpTo` + `saveState`, `launchSingleTop`, dan `restoreState`.
- `DetailKegiatanViewModel` hanya menerima `id`, lalu mencari kegiatan di `sumber.daftar` dengan `map` + `stateIn`, jadi detail ikut berubah kalau datanya berubah.

Layar detail kegiatan:

![Detail kegiatan](SS_Detail_Kegiatan.png)

## Riwayat Perubahan Minggu Ini (Modul 6)

| Nama | File | Perubahan |
| --- | --- | --- |
| Jeremi Pison Efrat Sianturi (124140195) | `gradle/libs.versions.toml`, `shared/build.gradle.kts`, `AndroidManifest.xml` | Memasang Ktor 3.3.1 (OkHttp Android, Darwin iOS) dan izin `INTERNET`. |
| Muhammad Arfa Raditya (124140015) | `data/KegiatanDto.kt`, `data/Jaringan.kt`, `data/KegiatanApi.kt`, `api/*` | DTO, `buatClient()`, API GET dan POST, dan mock API json-server di Render. |
| Muhammad Irfan Ramadhan (124140159) | `data/Pesan.kt`, `data/SumberKegiatanJaringan.kt`, `ui/DaftarUiState.kt`, `ui/DaftarViewModel.kt`, `ui/DaftarScreen.kt`, `ui/form/*` | `pesanUntuk`, sumber jaringan, tiga keadaan layar daftar, form kirim ke server. |
| Jeremi Pison Efrat Sianturi (124140195) | `ui/Daftar*.kt`, `data/KegiatanApi.kt`, `README.md` | Keadaan Kosong, alamat API, dan dokumentasi. |

## REST API (Modul 6)

Kami memakai mock API [json-server](https://github.com/typicode/json-server) (folder `api/`) yang di-deploy di Render:

`<ALAMAT_RENDER>`

| Metode | Endpoint | Fungsi |
| --- | --- | --- |
| GET | `/kegiatan` | Ambil semua kegiatan |
| GET | `/kegiatan/{id}` | Ambil satu kegiatan |
| POST | `/kegiatan` | Kirim kegiatan baru |

- `BASE_URL` ada di `data/KegiatanApi.kt`.
- Layar daftar punya keadaan Memuat, Berhasil, Kosong, dan Gagal (pesan dari `pesanUntuk` + tombol Coba lagi).

## Riwayat Perubahan Minggu Ini (Modul 7)

| Nama | File | Perubahan |
| --- | --- | --- |
| Muhammad Irfan Ramadhan (124140159) | `sqldelight/.../Kegiatan.sq`, `build.gradle.kts`, `shared/build.gradle.kts` | Memasang SQLDelight dan tabel Kegiatan. |
| Jeremi Pison Efrat Sianturi (124140195) | `data/DriverFactory*.kt`, `data/SumberKegiatanOffline.kt`, `ui/DaftarViewModel.kt`, `ui/DaftarScreen.kt` | Driver per platform, sumber offline-first (`pantauSemua`, `segarkan`), dan banner offline. |
| Muhammad Arfa Raditya (124140015) | `sqldelight/.../Draf.sq`, `data/PenyimpanDraf.kt`, `ui/form/FormKegiatanViewModel.kt`, `App.kt`, `README.md` | Draf form tersimpan otomatis dan dokumentasi modul 7. |

## Penyimpanan Lokal (Modul 7)

Daftar kegiatan disimpan di database lokal (SQLDelight). Saat mode pesawat, aplikasi tetap
menampilkan data terakhir dengan banner offline. Sejak modul ini, `DaftarUiState` diganti
dengan daftar dari database ditambah banner offline.

![Mode pesawat](SS_Mode_Pesawat.png)

Isi form disimpan otomatis sebagai draf, jadi tidak hilang saat aplikasi ditutup.

![Draf form](SS_Draf_Form.png)

## Riwayat Perubahan Minggu Ini (Modul 8)

| Nama | File | Perubahan |
| --- | --- | --- |
| Muhammad Arfa Raditya (124140015) | `platform/AmbilFoto.kt`, `platform/AmbilFotoPalsu.kt` | `expect fun rememberAmbilFoto` dan versi palsu dengan foto contoh tetap. |
| Muhammad Irfan Ramadhan (124140159) | `AmbilFoto.android.kt`, `AndroidManifest.xml`, `shared/build.gradle.kts` | Actual Android (`TakePicturePreview`) dan izin CAMERA. |
| Jeremi Pison Efrat Sianturi (124140195) | `AmbilFoto.ios.kt`, `Info.plist`, `platform/BukaPengaturan*.kt`, `ui/detail/LayarDetailKegiatan.kt`, `README.md` | Actual iOS (`UIImagePickerController`), jalur saat izin ditolak dengan tombol Buka Pengaturan, tombol di layar detail, dan dokumentasi. |

## Fitur Platform: Kamera (Modul 8)

Foto dipakai sebagai bukti kehadiran. Kebutuhannya ditulis di `commonMain` sebagai
`expect fun rememberAmbilFoto`, caranya ditulis di `androidMain` dan `iosMain`.
Hasilnya `ByteArray` supaya bisa dipakai di semua platform.

| | Kamera |
| --- | --- |
| Diminta saat | Ketuk Ambil foto bukti kehadiran |
| Kalau ditolak | Presensi tetap bisa dikirim tanpa foto, muncul tombol Buka Pengaturan |
| Di desktop | Tidak ada target desktop (seharusnya memilih berkas foto) |
| Versi palsu | Foto contoh tetap (`FOTO_CONTOH`) |

Izin diberikan:

![Izin diberikan](klip_izin_diberikan.gif)

Izin ditolak:

![Izin ditolak](klip_izin_ditolak.gif)

Versi iOS belum diuji karena kelompok tidak punya Mac. Build `:androidApp:assembleDebug` berhasil.

## Riwayat Perubahan Minggu Ini (Modul 9)

| Nama | File | Perubahan |
| --- | --- | --- |
| Muhammad Irfan Ramadhan (124140159) | `ai/Prompt.kt`, `ai/Pilihan.kt`, `ai/AsistenKegiatan.kt` | Prompt versi 1, daftar pilihan jenis/lokasi/status, interface asisten dan `AsistenPalsu`. |
| Muhammad Arfa Raditya (124140015) | `ui/asisten/AsistenViewModel.kt` dan tesnya | `AsistenUiState` (Kosong, Memuat, Saran, Gagal) dan `minta(isi)`. |
| Jeremi Pison Efrat Sianturi (124140195) | `ui/form/FormKegiatanScreen.kt`, `App.kt`, `README.md` | Tombol Minta saran AI di form, isi lokasi otomatis, dan dokumentasi. |

## Fitur AI (Modul 9)

Asisten membaca deskripsi kegiatan yang sedang diisi, lalu menyarankan **jenis**, **lokasi**, dan **status**.
Tombol "Minta saran AI" ada di bawah kolom Deskripsi. Kalau kolom lokasi masih kosong dan saran lokasinya
bukan "Tidak disebut", lokasi diisi otomatis. Form tetap bisa diisi manual; AI hanya membantu.

Susunan prompt versi 1 (`ai/Prompt.kt`, pilihan di `ai/Pilihan.kt`):

| Bagian | Isi |
| --- | --- |
| Peran | Membantu pengurus himpunan mahasiswa ITERA mencatat kegiatan |
| Konteks | Daftar `JENIS`, `LOKASI`, `STATUS`; pilih "Tidak disebut" bila lokasi tidak ditulis |
| Format | Jawab hanya dengan JSON sesuai skema |
| Contoh | "rapat pengurus besok sore di Labtek 3" → jenis Rapat, lokasi Labtek 3, status Dijadwalkan |

Saat ini form masih memakai `AsistenPalsu` (selalu menyarankan Rapat, Labtek 3, Dijadwalkan setelah 1 detik).
Nanti diganti dengan asisten sungguhan yang memanggil model AI.

![Saran AI](SS_Saran_AI.png)

## Riwayat Perubahan Minggu Ini (Modul 10)

| Nama | File | Perubahan |
| --- | --- | --- |
| Muhammad Irfan Ramadhan (124140159) | `ui/form/FormKegiatanUiStateTest.kt` | Empat unit test aturan `bisaSimpan`. |
| Jeremi Pison Efrat Sianturi (124140195) | `ui/form/FormKegiatanUiTest.kt`, `ui/DaftarUiTest.kt`, `ui/asisten/AsistenUiTest.kt`, `gradle/libs.versions.toml`, `shared/build.gradle.kts` | Tiga UI test dengan `runComposeUiTest` + Robolectric. |
| Muhammad Arfa Raditya (124140015) | `di/ModulAplikasi.kt`, `App.kt`, `di/ModulAplikasiTest.kt`, `gradle/libs.versions.toml`, `shared/build.gradle.kts`, `README.md` | Memasang Koin 4.1.1, modul data dan ui, layar memakai `koinViewModel`, modul uji, dan dokumentasi. |

## Testing dan DI (Modul 10)

### Jumlah test

Semua test lulus: **26 test, 0 gagal**.

| Jenis | Kelas | Jumlah |
| --- | --- | --- |
| Unit test UiState | `FormKegiatanUiStateTest` | 4 |
| Unit test ViewModel | `FormKegiatanViewModelTest` | 5 |
| Unit test ViewModel | `AsistenViewModelTest` | 3 |
| Unit test modul Koin | `ModulAplikasiTest` | 2 |
| Unit test sumber data | `SumberKegiatanPalsuTest`, `SumberKegiatanPalsuDaftarTest`, `SumberKegiatanPalsuTambahTest` | 7 |
| Unit test bawaan template | `SharedCommonTest`, `SharedLogicAndroidHostTest` | 2 |
| UI test (`runComposeUiTest` + Robolectric) | `FormKegiatanUiTest`, `DaftarUiTest`, `AsistenUiTest` | 3 |

Jadi ada 12 unit test untuk UiState dan ViewModel, 23 unit test seluruhnya, dan 3 UI test untuk layar form, daftar, dan saran AI.

### Fake yang dipakai

Semua test berjalan tanpa jaringan sungguhan dan tanpa kunci API. `DaftarUiTest` tidak butuh fake,
cukup daftar `Kegiatan` yang ditulis langsung di test lalu diberikan ke `DaftarKegiatan`.

| Fake | Menggantikan | Dipakai di |
| --- | --- | --- |
| `SumberKegiatanPalsu` | Data kegiatan dari server | Test sumber data, `ModulAplikasiTest` |
| `DrafUji` | `PenyimpanDrafDb` (database SQLDelight) | `FormKegiatanViewModelTest`, `FormKegiatanUiTest`, `AsistenUiTest`, `ModulAplikasiTest` |
| `AsistenPalsu` | Asisten AI sungguhan, selalu berhasil memberi saran | `AsistenViewModelTest`, `FormKegiatanUiTest` |
| `AsistenGagal` | Asisten AI yang gagal (kuota habis, timeout, JSON rusak) | `AsistenViewModelTest`, `AsistenUiTest`, `ModulAplikasiTest` |
| `MockEngine` (Ktor) | Server REST, membalas tanpa jaringan | `FormKegiatanViewModelTest`, `FormKegiatanUiTest`, `AsistenUiTest`, `ModulAplikasiTest` |

### Dependency injection dengan Koin

Sebelumnya `App.kt` merakit semua objek sendiri dengan `remember` (client, API, database, sumber data) lalu
membuat ViewModel dengan `viewModel { ... }`. Sekarang perakitan dipindahkan ke `di/ModulAplikasi.kt`:

- `dataModule` berisi `single` untuk `HttpClient`, `KegiatanApi`, `PresensiDb`, ketiga sumber data,
  `PenyimpanDraf`, dan `AsistenKegiatan`.
- `uiModule` berisi `viewModel` untuk `DaftarViewModel`, `FormKegiatanViewModel`, `AsistenViewModel`,
  dan `DetailKegiatanViewModel` (menerima `id` dari rute lewat `parametersOf(id)`).
- `DriverFactory` berbeda di Android dan iOS, jadi didaftarkan dari `App` lewat
  `modules(module { single { driverFactory } }, dataModule, uiModule)`.

| Kata | Artinya di proyek ini |
| --- | --- |
| `single { }` | Satu objek untuk seluruh aplikasi. Semua layar berbagi client, database, dan sumber data yang sama, jadi data yang ditulis satu layar terlihat di layar lain. |
| `viewModel { }` | ViewModel yang ikut umur layar. Dibuat saat layar dibuka, bertahan saat layar diputar, dan dibuang saat layar ditutup. |

Isi layar tidak berubah. Yang berubah hanya cara memperoleh ViewModel: `koinViewModel()` di `App.kt`.

`ModulAplikasiTest` memakai `uiModule` yang sama dengan aplikasi, sedangkan `dataModule` diganti `modulUji`
yang berisi fake. Kalau ada definisi yang lupa didaftarkan, `get()` gagal di test ini, bukan saat aplikasi dibuka.

### Menjalankan test

```bash
./gradlew :shared:testAndroidHostTest
```

Di Windows pakai `gradlew.bat :shared:testAndroidHostTest`. Laporan HTML ada di
`shared/build/reports/tests/testAndroidHostTest/index.html`. Saat pertama kali dijalankan, Robolectric
mengunduh berkas Android sehingga lebih lama; kalau gagal karena unduhan, jalankan sekali lagi.
