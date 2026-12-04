package com.itera.pam.p7

import com.itera.pam.p7.db.AppDatabase
import com.itera.pam.p7.db.DatabaseDriverFactory
import java.nio.file.Files
import kotlin.test.Test
import kotlin.test.assertEquals

class DatabasePersistenceTest {
    @Test
    fun catatanDanPreferensiTetapAdaSetelahDatabaseDibukaUlang() {
        val directory = Files.createTempDirectory("if25-p7-test").toFile()
        val databaseFile = directory.resolve("catatan.db")
        val previousPath = System.getProperty("handson.database.path")
        System.setProperty("handson.database.path", databaseFile.absolutePath)
        try {
            DatabaseDriverFactory().createDriver().use { driver ->
                val database = AppDatabase(driver)
                database.catatanQueries.insertCatatan("Belajar", "SQLDelight offline")
                database.preferensiQueries.upsert("jumlah_dibuka", "3")
            }
            DatabaseDriverFactory().createDriver().use { driver ->
                val database = AppDatabase(driver)
                val catatan = database.catatanQueries.selectAll().executeAsList().single()
                assertEquals("Belajar", catatan.judul)
                assertEquals("SQLDelight offline", catatan.isi)
                assertEquals("3", database.preferensiQueries.selectByKey("jumlah_dibuka")
                    .executeAsOne())
                database.catatanQueries.deleteById(catatan.id)
                assertEquals(emptyList(), database.catatanQueries.selectAll().executeAsList())
            }
        } finally {
            if (previousPath == null) System.clearProperty("handson.database.path")
            else System.setProperty("handson.database.path", previousPath)
            directory.deleteRecursively()
        }
    }
}
