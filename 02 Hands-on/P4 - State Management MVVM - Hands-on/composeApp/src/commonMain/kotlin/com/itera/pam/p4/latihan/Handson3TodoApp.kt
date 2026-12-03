package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class Todo(
    val id: Int,
    val text: String,
    val done: Boolean
)

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val input: String = ""
)

class TodoViewModel : ViewModel() {

    private val _uiState =
        MutableStateFlow(TodoUiState())

    val uiState: StateFlow<TodoUiState> =
        _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update {
            it.copy(input = text)
        }
    }

    fun addTodo() {
        _uiState.update { state ->
            if (state.input.isBlank()) {
                state
            } else {
                val todo = Todo(
                    id = state.todos.size,
                    text = state.input.trim(),
                    done = false
                )

                state.copy(
                    todos = state.todos + todo,
                    input = ""
                )
            }
        }
    }

    fun toggleTodo(id: Int) {
        _uiState.update { state ->
            state.copy(
                todos = state.todos.map { todo ->
                    if (todo.id == id) {
                        todo.copy(done = !todo.done)
                    } else {
                        todo
                    }
                }
            )
        }
    }
}

@Composable
fun Handson3Screen(
    viewModel: TodoViewModel =
        viewModel { TodoViewModel() }
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("Latihan 3: Todo App dengan ViewModel")

        OutlinedTextField(
            value = uiState.input,
            onValueChange = viewModel::onInputChange,
            label = { Text("Todo") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = viewModel::addTodo,
            enabled = uiState.input.isNotBlank()
        ) {
            Text("Tambah")
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 320.dp)
        ) {
            items(
                uiState.todos,
                key = { it.id }
            ) { todo ->
                Row(
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = {
                            viewModel.toggleTodo(todo.id)
                        }
                    )

                    Text(todo.text)
                }
            }
        }
    }
}
