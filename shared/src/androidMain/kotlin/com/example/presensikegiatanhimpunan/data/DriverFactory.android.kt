package com.example.presensikegiatanhimpunan.data

import android.content.Context
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.example.presensikegiatanhimpunan.db.PresensiDb

actual class DriverFactory(private val context: Context) {
    actual fun createDriver(): SqlDriver =
        AndroidSqliteDriver(PresensiDb.Schema, context, "presensi.db")
}
