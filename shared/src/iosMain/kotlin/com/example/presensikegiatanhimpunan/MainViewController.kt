package com.example.presensikegiatanhimpunan

import androidx.compose.ui.window.ComposeUIViewController
import com.example.presensikegiatanhimpunan.data.DriverFactory

fun MainViewController() = ComposeUIViewController { App(DriverFactory()) }