package com.example.todoco.feature.ui.main.addTodo

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.todoco.feature.component.CustomButton
import com.example.todoco.feature.component.CustomDropdownField
import com.example.todoco.feature.component.CustomTextField
import com.example.todoco.feature.model.PriorityType
import com.example.todoco.ui.theme.colorBlue
import com.example.todoco.ui.theme.colorOrange
import com.example.todoco.ui.theme.colorRed
import com.example.todoco.ui.theme.colorSelect

@Composable
fun AddToDoScreen(innerPadding: PaddingValues) {

    val todoVM = hiltViewModel<AddTodoViewModel>()
    val todoState by todoVM.todoState.collectAsState()
    val todoResult by todoVM.todoResult.collectAsState()
    val groups by todoVM.groups.collectAsState()

    val context = LocalContext.current



    LaunchedEffect(todoResult) {
        when (todoResult) {
            is AddTodoResult.Success -> {
                Toast.makeText(context, "Todo başarıyla eklendi 🎉", Toast.LENGTH_SHORT).show()
                todoVM.setIdle()
            }
            is AddTodoResult.Error -> {
                Toast.makeText(context, (todoResult as AddTodoResult.Error).message, Toast.LENGTH_SHORT).show()
                todoVM.setIdle()
            }
            else -> {}
        }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 20.dp, vertical = 40.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("YENİ BİR TODO EKLEYİN", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.size(30.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column(modifier = Modifier.weight(0.4f)) {
                LazyColumn {
                    items(PriorityType.entries) { it ->

                        val colorPriority = when (it.name) {
                            "LOW" -> MaterialTheme.colorScheme.colorBlue
                            "MEDIUM" -> MaterialTheme.colorScheme.colorOrange
                            "HIGH" -> MaterialTheme.colorScheme.colorRed
                            else -> MaterialTheme.colorScheme.primary
                        }
                        val isSelected = todoState.priorityType == it

                        val colorPicker =
                            if (isSelected) MaterialTheme.colorScheme.colorSelect else Color.Transparent

                        if (isSelected) {
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .background(colorPicker, RoundedCornerShape(10.dp))
                                .border(2.dp, Color.Black, RoundedCornerShape(10.dp))
                                .clickable {
                                    todoVM.onEvent(AddTodoEvent.PriorityTypeChanged(it))
                                }
                                .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .background(colorPriority, RoundedCornerShape(25.dp))
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(it.name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            }
                        } else {
                            Row(modifier = Modifier
                                .fillMaxWidth()
                                .background(colorPicker, RoundedCornerShape(10.dp))
                                .clickable {
                                    todoVM.onEvent(AddTodoEvent.PriorityTypeChanged(it))
                                }
                                .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(25.dp)
                                        .background(colorPriority, RoundedCornerShape(25.dp))
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(it.name, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.size(10.dp))

                    }
                }
            }
            Spacer(modifier = Modifier.weight(0.1f))
            Column(modifier = Modifier.weight(0.5f)) {
                val groupNames = groups.map { it.groupName }
                var selectedGroup by remember { mutableStateOf("") }

                LaunchedEffect(todoResult) {
                    if (todoResult is AddTodoResult.Success) {
                        selectedGroup = ""
                    }
                }

                CustomDropdownField(
                    textFieldHeader = "Grup Seçiniz",
                    options = groupNames,
                    selectedOption = selectedGroup,
                    onOptionSelected = { selectedName ->
                        selectedGroup = selectedName

                        val selectedGroupId = groups.find { it.groupName == selectedName }?.id
                        if (selectedGroupId != null) {
                            todoVM.onEvent(AddTodoEvent.GroupIdChanged(selectedGroupId))
                        }
                    }
                )

            }

        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            horizontalArrangement = Arrangement.Center,
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                CustomTextField("Not Başlığı", true, todoState.title) {
                    todoVM.onEvent(AddTodoEvent.TitleChanged(it))
                }
                Spacer(modifier = Modifier.size(15.dp))
                CustomTextField("Not İçeriği", true, todoState.content, true) {
                    todoVM.onEvent(AddTodoEvent.ContentChanged(it))
                }
            }

        }
        Spacer(modifier = Modifier.size(15.dp))
        Row(
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CustomButton("Todo Oluştur") {
                todoVM.onEvent(AddTodoEvent.AddTodo)
            }
        }
        if (todoResult is AddTodoResult.Loading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
        }


    }


}