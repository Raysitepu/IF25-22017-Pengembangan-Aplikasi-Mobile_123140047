package com.itera.pam.p3

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p3.latihan.*

@Composable
fun App() {
    MaterialTheme {
        var halaman by remember { mutableStateOf(0) }

        Surface(
            modifier = Modifier.fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .safeContentPadding()
                    .padding(16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (halaman != 0) {
                    OutlinedButton(
                        onClick = { halaman = 0 }
                    ) {
                        Text("Kembali")
                    }
                }

                when (halaman) {
                    0 -> {
                        Text(
                            "Hands-on Pertemuan 3",
                            style = MaterialTheme.typography.titleLarge
                        )

                        Button(onClick = { halaman = 1 }) {
                            Text("Hands-on 1 - ProfileCard")
                        }

                        Button(onClick = { halaman = 2 }) {
                            Text("Hands-on 2 - Login Form")
                        }

                        Button(onClick = { halaman = 3 }) {
                            Text("Hands-on 3 - Product List")
                        }
                    }

                    1 -> Handson1Screen()
                    2 -> Handson2Screen()
                    3 -> Handson3Screen()
                }
            }
        }
    }
}
