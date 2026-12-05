package com.example.presensikegiatanhimpunan.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.presensikegiatanhimpunan.model.Kegiatan

@Composable
fun DaftarScreen(vm: DaftarViewModel, onTambah: () -> Unit, onPilih: (Kegiatan) -> Unit) {
    val state by vm.uiState.collectAsState()
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        when (val s = state) {
            DaftarUiState.Memuat -> CircularProgressIndicator()
            is DaftarUiState.Berhasil -> LayarUtama(s.kegiatan, onTambah, onPilih)
            DaftarUiState.Kosong -> Text("Belum ada kegiatan.")
            is DaftarUiState.Gagal -> PesanGagal(s.pesan, vm::muat)
        }
    }
}

@Composable
fun PesanGagal(pesan: String, onCobaLagi: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(pesan)
        Button(onClick = onCobaLagi) { Text("Coba lagi") }
    }
}
