package com.example.todoco.feature.ui.main.home.group

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todoco.feature.component.CustomButton
import com.example.todoco.feature.component.CustomDropdownField
import com.example.todoco.feature.component.CustomTextField
import com.example.todoco.feature.component.TodoItem
import com.example.todoco.feature.model.Todo
import com.example.todoco.feature.ui.main.home.HomeViewModel
import com.example.todoco.feature.ui.main.home.board.BoardEvent

@Composable
fun GroupContentScreen() {
    val viewModel = hiltViewModel<HomeViewModel>()
    val todos by viewModel.groupTodos.collectAsState()
    val allGroups by viewModel.allGroups.collectAsState()
    val selectedGroup by viewModel.selectedGroup.collectAsState()
    val context = LocalContext.current

    var selectedTodo by remember { mutableStateOf<Todo?>(null) }
    var showAddGroupDialog by remember { mutableStateOf(false) }
    var showEditGroupDialog by remember { mutableStateOf(false) }
    var newGroupName by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.2f)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                val groupNames = allGroups.map { it.groupName }
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.8f)) {
                    CustomDropdownField(
                        textFieldHeader = "Grup Seçiniz",
                        options = groupNames,
                        selectedOption = selectedGroup?.groupName ?: "",
                        onOptionSelected = {
                            val selected = allGroups.find { group -> group.groupName == it }
                            selected?.let { group ->
                                viewModel.groupOnEvent(
                                    GroupEvent.SelectGroup(
                                        group
                                    )
                                )
                            }
                        }
                    )
                }

                Column(modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight()
                    .weight(0.2f),
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.Center) {
                    IconButton(
                        onClick = { showEditGroupDialog = true },
                        modifier = Modifier.padding(start = 16.dp)
                    ) {
                        Icon(Icons.Filled.Edit, contentDescription = "GrupDüzenle")
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .background(Color.White),
                contentPadding = PaddingValues(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (todos.isNotEmpty()) {
                    itemsIndexed(todos.chunked(2)) { _, rowTodos ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            rowTodos.forEach { todo ->
                                TodoItem(
                                    todo = todo,
                                    onCompleted = { viewModel.boardOnEvent(BoardEvent.Completed(todo)) },
                                    onDelete = { viewModel.boardOnEvent(BoardEvent.Delete(todo)) },
                                    onEdit = { viewModel.boardOnEvent(BoardEvent.Edit(todo)) },
                                    isBig = false,
                                    modifier = Modifier.clickable { selectedTodo = todo }
                                )
                            }
                            if (rowTodos.size < 2) Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                } else {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text("Görev bulunamadı")
                        }
                    }
                }

            }
        }

        FloatingActionButton(
            onClick = { showAddGroupDialog = true },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(Icons.Filled.Add, contentDescription = "Yeni Grup Ekle")
        }
    }

    if (showAddGroupDialog) {
        Dialog(
            onDismissRequest = { showAddGroupDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .wrapContentHeight()
                    .background(Color.White)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Column {
                    CustomTextField(
                        "Grup adını giriniz",
                        true,
                        text = newGroupName,
                        false
                    ) {
                        newGroupName = it
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    CustomButton("Ekle") {
                        if (newGroupName.isNotBlank()) {
                            viewModel.groupOnEvent(GroupEvent.Add(newGroupName))
                            newGroupName = ""
                            showAddGroupDialog = false
                        }
                    }
                }
            }
        }
    }
    if (showEditGroupDialog) {
        selectedGroup?.let { group ->
            Dialog(
                onDismissRequest = { showEditGroupDialog = false },
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.9f)
                        .wrapContentHeight()
                        .background(Color.White, shape = RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column {
                        CustomTextField(
                            "Grup adını giriniz",
                            true,
                            text = newGroupName.ifEmpty { group.groupName },
                            false
                        ) { input ->
                            newGroupName = input
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(modifier = Modifier.weight(0.4f)){
                                CustomButton("Düzenle") {
                                    if (newGroupName.isNotBlank()) {
                                        viewModel.groupOnEvent(GroupEvent.Edit(group.id, newGroupName))
                                        newGroupName = ""
                                        showEditGroupDialog = false
                                    }
                                }
                            }
                            Column(modifier = Modifier.weight(0.4f)){
                                CustomButton("Sil") {
                                    viewModel.groupOnEvent(GroupEvent.Delete(group.id))
                                    showEditGroupDialog = false
                                }
                            }
                        }
                    }
                }
            }
        } ?: run {
            showEditGroupDialog = false
            Toast.makeText(context, "Lütfen bir grup seçiniz", Toast.LENGTH_SHORT).show()
        }
    }



    selectedTodo?.let { todo ->
        Dialog(
            onDismissRequest = { selectedTodo = null },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.9f)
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
                        viewModel.boardOnEvent(BoardEvent.Edit(todo))
                        selectedTodo = null
                    },
                    isBig = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
