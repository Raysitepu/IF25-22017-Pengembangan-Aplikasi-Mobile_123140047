package com.itera.pam.p6.latihan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun Handson3Screen() {
    val holder = remember { UserListStateHolder() }
    val state by holder.state.collectAsState()
    val scope = rememberCoroutineScope()
    LaunchedEffect(holder) { holder.load() }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Daftar Pengguna")
        when (val current = state) {
            UiState.Loading -> CircularProgressIndicator()
            is UiState.Success -> {
                if (current.users.isEmpty()) Text("Belum ada pengguna.")
                LazyColumn(modifier = Modifier.heightIn(max = 400.dp)) {
                    items(current.users, key = { it.id }) { user ->
                        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                            Column(Modifier.padding(12.dp)) {
                                Text(user.name)
                                Text(user.email)
                            }
                        }
                    }
                }
            }
            is UiState.Error -> {
                Text("Error: ${current.message}")
                Button(onClick = { scope.launch { holder.load() } }) { Text("Coba Lagi") }
            }
        }
    }
}
