package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

@Composable
fun Handson3Screen(database: AppDatabase) {
    val repository = remember(database) { CatatanRepository(database) }
    val catatanFlow = remember(repository) { repository.getAll() }
    val catatanList by catatanFlow.collectAsState(initial = emptyList())
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Catatan Offline")
        OutlinedTextField(judul, { judul = it }, label = { Text("Judul") })
        OutlinedTextField(isi, { isi = it }, label = { Text("Isi") })
        Button(onClick = {
            repository.tambah(judul.trim(), isi.trim())
            judul = ""
            isi = ""
        }, enabled = judul.isNotBlank()) { Text("Tambah") }
        if (catatanList.isEmpty()) Text("Belum ada catatan.")
        LazyColumn(modifier = Modifier.heightIn(max = 360.dp)) {
            items(catatanList, key = { it.id }) { catatan ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(Modifier.padding(12.dp)) {
                        Text(catatan.judul)
                        Text(catatan.isi)
                        Button(onClick = { repository.hapus(catatan.id) }) { Text("Hapus") }
                    }
                }
            }
        }
    }
}
