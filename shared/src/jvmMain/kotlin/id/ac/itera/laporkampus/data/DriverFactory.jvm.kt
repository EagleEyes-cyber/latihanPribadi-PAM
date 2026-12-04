package id.ac.itera.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import java.io.File
import java.util.Properties

actual class DriverFactory {
    actual fun createDriver(): SqlDriver {
        val dbFile = File("laporkampus.db")
        val dbBaru = !dbFile.exists()
        val driver = JdbcSqliteDriver("jdbc:sqlite:${dbFile.absolutePath}", Properties())
        if (dbBaru) {
            LaporKampusDb.Schema.create(driver)
        }
        return driver
    }
}
