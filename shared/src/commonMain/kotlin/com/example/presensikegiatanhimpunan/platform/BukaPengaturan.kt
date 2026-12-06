package com.example.presensikegiatanhimpunan.platform

import androidx.compose.runtime.Composable

// Membuka halaman pengaturan aplikasi, dipakai saat izin ditolak.
@Composable
expect fun rememberBukaPengaturan(): () -> Unit
