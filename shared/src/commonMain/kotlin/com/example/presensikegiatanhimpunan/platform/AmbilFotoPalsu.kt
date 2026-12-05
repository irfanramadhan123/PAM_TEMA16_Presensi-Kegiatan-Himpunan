package com.example.presensikegiatanhimpunan.platform

import androidx.compose.runtime.Composable

// Versi palsu: selalu mengembalikan foto contoh tetap, tanpa kamera.
val FOTO_CONTOH = byteArrayOf(1, 2, 3)

@Composable
fun rememberAmbilFotoPalsu(hasil: (ByteArray?) -> Unit): () -> Unit = { hasil(FOTO_CONTOH) }
