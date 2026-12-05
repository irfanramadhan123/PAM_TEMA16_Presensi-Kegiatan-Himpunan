package com.example.presensikegiatanhimpunan.platform

import androidx.compose.runtime.Composable

// Hasil null berarti izin ditolak atau pengguna membatalkan kamera.
@Composable
expect fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit
