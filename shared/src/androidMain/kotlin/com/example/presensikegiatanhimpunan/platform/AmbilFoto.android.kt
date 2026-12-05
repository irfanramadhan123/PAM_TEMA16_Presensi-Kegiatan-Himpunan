package com.example.presensikegiatanhimpunan.platform

import androidx.compose.runtime.Composable

@Composable
actual fun rememberAmbilFoto(hasil: (ByteArray?) -> Unit): () -> Unit =
    { hasil(null) } // TODO: diisi implementasi asli
