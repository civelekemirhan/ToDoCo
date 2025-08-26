package com.example.todoco.feature.ui.main.addTodo

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoco.data.datastore.TokenDataStore
import com.example.todoco.data.domain.GroupRepository
import com.example.todoco.data.domain.TodoRepository
import com.example.todoco.feature.model.Group
import com.example.todoco.feature.model.PriorityType
import com.example.todoco.feature.model.TodoRequest
import com.example.todoco.feature.ui.auth.login.LoginResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import javax.inject.Inject

@HiltViewModel
class AddTodoViewModel @Inject constructor(
    private val todoRepository: TodoRepository,
    private val groupRepository: GroupRepository,
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    private val _todoState = MutableStateFlow(TodoState())
    val todoState: StateFlow<TodoState> = _todoState.map { it }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), TodoState())

    private val _todoResult = MutableStateFlow<AddTodoResult>(AddTodoResult.Idle)
    val todoResult: StateFlow<AddTodoResult> = _todoResult

    private val _groups = MutableStateFlow<List<Group>>(emptyList())
    val groups: StateFlow<List<Group>> = _groups

    init {

        viewModelScope.launch {
            val token = tokenDataStore.getAccessToken()
            Log.d("accessTOken", token ?: "Token yok")
        }

        viewModelScope.launch {
            try {
                val response = groupRepository.getAllGroups()
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.payload != null) {
                        _groups.value=body.payload
                        setIdle()
                    } else {
                        _todoResult.value = AddTodoResult.Error(body?.errorMessage!!.exception.message ?: "Gruplar alınamadı")
                        setIdle()
                    }
                } else {
                    _todoResult.value = AddTodoResult.Error("Sunucu hatası: ${response.code()}")
                    setIdle()
                }
            } catch (e: Exception) {
                _todoResult.value = AddTodoResult.Error("Hata: ${e.message}")
                setIdle()
            }
        }
    }

    fun onEvent(event: AddTodoEvent) {
        when (event) {

            AddTodoEvent.AddTodo -> {
                val todoRequest = TodoRequest(
                    title = _todoState.value.title,
                    content = _todoState.value.content,
                    priorityType = _todoState.value.priorityType,
                    groupId = _todoState.value.groupId
                )
                viewModelScope.launch {
                    _todoResult.value = AddTodoResult.Loading
                    try {
                        val response = todoRepository.addTodo(todoRequest)
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body?.payload != null) {
                                _todoResult.value = AddTodoResult.Success(body.payload)
                                clearTodoState()
                            } else {
                                _todoResult.value = AddTodoResult.Error("Sunucudan boş cevap geldi")
                            }
                        } else {
                            val errorJson = response.errorBody()?.string()
                            val errorMessage = try {
                                val json = Json.parseToJsonElement(errorJson!!)
                                json.jsonObject["errorMessage"]?.jsonObject
                                    ?.get("exception")?.jsonObject
                                    ?.get("message")?.jsonPrimitive?.content
                                    ?: "Bilinmeyen hata"
                            } catch (e: Exception) {
                                "Bilinmeyen hata"
                            }
                            _todoResult.value = AddTodoResult.Error(errorMessage)
                        }

                    }catch (e:Exception){
                        Log.e("AddTodo", "Todo ekleme hatası", e)
                        _todoResult.value = AddTodoResult.Error("Hata: ${e.message}")
                    }
                }
            }

            is AddTodoEvent.ContentChanged -> {
                _todoState.update { it.copy(content = event.content) }
            }

            is AddTodoEvent.GroupIdChanged -> {
                _todoState.update { it.copy(groupId = event.groupId) }
            }

            is AddTodoEvent.PriorityTypeChanged -> {
                _todoState.update { it.copy(priorityType = event.priorityType) }
            }

            is AddTodoEvent.TitleChanged -> {
                _todoState.update { it.copy(title = event.title) }
            }
        }
    }


    private fun clearTodoState() {
        _todoState.update {
            it.copy(
                title = "",
                content = "",
                priorityType = PriorityType.LOW,
                groupId = 1
            )
        }
    }

    fun setIdle() {
        _todoResult.value = AddTodoResult.Idle
    }
}
