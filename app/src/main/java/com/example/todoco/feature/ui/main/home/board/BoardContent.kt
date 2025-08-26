package com.example.todoco.feature.ui.main.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todoco.feature.component.TodoItem
import com.example.todoco.feature.model.Todo
import com.example.todoco.feature.ui.main.home.board.BoardEvent


@Composable
fun BoardContentScreen() {
    val viewModel = hiltViewModel<HomeViewModel>()
    val todos by viewModel.boardTodos.collectAsState()

    var selectedTodo by remember { mutableStateOf<Todo?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Color.White),
        contentPadding = PaddingValues(10.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        itemsIndexed(todos.chunked(2)) { _, rowTodos ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowTodos.forEach { todo ->
                    TodoItem(
                        todo = todo,
                        onCompleted = {
                            viewModel.boardOnEvent(BoardEvent.Completed(todo))
                        },
                        onDelete = {
                            viewModel.boardOnEvent(BoardEvent.Delete(todo))
                        },
                        onEdit = {
                            viewModel.boardOnEvent(BoardEvent.Edit(todo))
                        },
                        isBig = false,
                        modifier = Modifier.clickable { selectedTodo = todo }
                    )
                }
                if (rowTodos.size < 2) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }


    selectedTodo?.let { todo ->
        Dialog(
            onDismissRequest = { selectedTodo = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .wrapContentHeight(),
                contentAlignment = Alignment.Center
            ) {
                TodoItem(
                    todo = todo,
                    onCompleted = {
                        viewModel.boardOnEvent(BoardEvent.Completed(todo))
                        selectedTodo = null
                    },
                    onDelete = {
                        viewModel.boardOnEvent(BoardEvent.Delete(todo))
                        selectedTodo = null
                    },
                    onEdit = {
                        //viewModel.boardOnEvent(BoardEvent.Edit(todo))
                        selectedTodo = null
                    },
                    isBig = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
