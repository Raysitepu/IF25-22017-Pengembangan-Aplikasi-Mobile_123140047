package com.itera.pam.p10.latihan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p10.MockAiRepository
import kotlinx.coroutines.launch

data class ChatMessage(val isUser: Boolean, val text: String)

@Composable
fun Handson3Screen() {
    var messages by remember { mutableStateOf(emptyList<ChatMessage>()) }
    var input by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    val repository = remember { MockAiRepository() }
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }

    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Chat AI (Mock)")
        LazyColumn(state = listState, modifier = Modifier.fillMaxWidth().height(320.dp)) {
            items(messages) { message ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement =
                    if (message.isUser) Arrangement.End else Arrangement.Start) {
                    Surface(
                        modifier = Modifier.widthIn(max = 280.dp).padding(vertical = 4.dp),
                        shape = MaterialTheme.shapes.medium,
                        color = if (message.isUser) MaterialTheme.colorScheme.primaryContainer
                            else MaterialTheme.colorScheme.surfaceVariant
                    ) { Text(message.text, Modifier.padding(12.dp)) }
                }
            }
        }
        if (isLoading) CircularProgressIndicator(modifier = Modifier.size(24.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(input, { input = it }, label = { Text("Pesan") }, modifier = Modifier.weight(1f))
            Button(enabled = input.isNotBlank() && !isLoading, onClick = {
                val pertanyaan = input.trim()
                messages = messages + ChatMessage(true, pertanyaan)
                input = ""
                isLoading = true
                scope.launch {
                    try {
                        val hasil = repository.ask(buildPrompt(pertanyaan))
                            .getOrElse { "Error: ${it.message}" }
                        messages = messages + ChatMessage(false, hasil)
                    } finally {
                        isLoading = false
                    }
                }
            }) { Text("Kirim") }
        }
    }
}
