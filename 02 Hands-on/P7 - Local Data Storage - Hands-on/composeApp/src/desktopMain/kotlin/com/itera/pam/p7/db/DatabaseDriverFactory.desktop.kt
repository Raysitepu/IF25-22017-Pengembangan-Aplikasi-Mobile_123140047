package com.itera.pam.p7.db

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val databaseFile = File(System.getProperty("handson.database.path")
            ?: File(System.getProperty("user.home"), ".if25/handson-p7.db").path)
        databaseFile.absoluteFile.parentFile.mkdirs()
        val driver = JdbcSqliteDriver("jdbc:sqlite:${databaseFile.absolutePath}")
        try {
            val version = driver.executeQuery(null, "PRAGMA user_version", { cursor ->
                check(cursor.next().value)
                QueryResult.Value(cursor.getLong(0) ?: 0L)
            }, 0).value
            val schema = AppDatabase.Schema
            when {
                version == 0L -> schema.create(driver)
                version < schema.version -> schema.migrate(driver, version, schema.version)
                version > schema.version -> error("Versi database lebih baru dari aplikasi")
            }
            driver.execute(null, "PRAGMA user_version = ${schema.version}", 0)
            return driver
        } catch (e: Exception) {
            driver.close()
            throw e
        }
    }
}
