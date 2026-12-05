package com.example.presensikegiatanhimpunan.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.presensikegiatanhimpunan.model.Kegiatan

@Composable
fun DaftarScreen(vm: DaftarViewModel, onTambah: () -> Unit, onPilih: (Kegiatan) -> Unit) {
    val kegiatan by vm.kegiatan.collectAsState()
    val pesan by vm.pesan.collectAsState()
    val menyegarkan by vm.menyegarkan.collectAsState()

    Column(Modifier.fillMaxSize()) {
        pesan?.let {
            Row(
                Modifier.fillMaxWidth().background(Color(0xFFF6EDCF)).padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(it, Modifier.weight(1f))
                TextButton(onClick = vm::muat) { Text("Coba lagi") }
            }
        }
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            when {
                kegiatan.isNotEmpty() -> LayarUtama(kegiatan, onTambah, onPilih)
                menyegarkan -> CircularProgressIndicator()
                pesan != null -> PesanGagal("Belum ada data tersimpan.", vm::muat)
                else -> Text("Belum ada kegiatan.")
            }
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
