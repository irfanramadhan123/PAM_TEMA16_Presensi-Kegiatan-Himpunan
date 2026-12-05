package com.example.presensikegiatanhimpunan.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.example.presensikegiatanhimpunan.db.PresensiDb

actual class DriverFactory() {
    actual fun createDriver(): SqlDriver =
        NativeSqliteDriver(PresensiDb.Schema, "presensi.db")
}
