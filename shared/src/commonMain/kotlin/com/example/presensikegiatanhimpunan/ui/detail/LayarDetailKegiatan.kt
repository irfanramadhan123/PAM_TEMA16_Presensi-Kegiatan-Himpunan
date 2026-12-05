package com.example.presensikegiatanhimpunan.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.presensikegiatanhimpunan.model.Kegiatan
import com.example.presensikegiatanhimpunan.ui.LabelStatusKegiatan

@Composable
fun LayarDetailKegiatan(kegiatan: Kegiatan?, kembali: () -> Unit, ubah: () -> Unit) {
    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        TextButton(onClick = kembali) { Text("Kembali") }
        if (kegiatan == null) {
            CircularProgressIndicator()
        } else {
            Text(kegiatan.nama, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            LabelStatusKegiatan(kegiatan.status)
            Text("Lokasi: ${kegiatan.lokasi}")
            Text("Tanggal: ${kegiatan.tanggal}")
            Text(kegiatan.deskripsi ?: "Tidak ada deskripsi")
            Row { Button(onClick = ubah) { Text("Ubah") } }
        }
    }
}
