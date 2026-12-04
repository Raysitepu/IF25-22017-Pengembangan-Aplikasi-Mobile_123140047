package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission

@Composable
fun Handson2Screen() {
    var diizinkan by remember { mutableStateOf(hasCameraPermission()) }
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")
        Text(if (diizinkan) "Izin kamera diberikan." else "Izin kamera belum diberikan. Aktifkan melalui pengaturan aplikasi.")
        Text("Pada iOS/Desktop, pemeriksaan ini memakai stub sesuai cakupan latihan.")
        Button(onClick = { diizinkan = hasCameraPermission() }) { Text("Periksa Ulang Izin") }
    }
}
