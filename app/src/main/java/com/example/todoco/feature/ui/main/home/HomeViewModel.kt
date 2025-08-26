package com.example.todoco.feature.ui.main.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoco.data.domain.GroupRepository
import com.example.todoco.data.domain.TodoRepository
import com.example.todoco.feature.model.Group
import com.example.todoco.feature.model.GroupRequest
import com.example.todoco.feature.model.Todo
import com.example.todoco.feature.model.TodoRequest
import com.example.todoco.feature.ui.main.home.board.BoardEvent
import com.example.todoco.feature.ui.main.home.group.GroupEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val todoRepository: TodoRepository,
    private val groupRepository: GroupRepository
) : ViewModel() {

    private val _boardTodos = MutableStateFlow<List<Todo>>(emptyList())
    val boardTodos: StateFlow<List<Todo>> = _boardTodos

    private val _groupTodos = MutableStateFlow<List<Todo>>(emptyList())
    val groupTodos: StateFlow<List<Todo>> = _groupTodos

    private val _allGroups = MutableStateFlow<List<Group>>(emptyList())
    val allGroups: StateFlow<List<Group>> = _allGroups

    private val _todoResult = MutableStateFlow<HomeResult>(HomeResult.Idle)
    val todoResult: StateFlow<HomeResult> = _todoResult

    private val _todoRequest = MutableStateFlow<TodoRequest?>(null)
    val todoRequest: StateFlow<TodoRequest?> = _todoRequest

    private val _selectedGroup = MutableStateFlow<Group?>(null)
    val selectedGroup: StateFlow<Group?> = _selectedGroup

    init {
        viewModelScope.launch {
            fetchTodos()
        }

        viewModelScope.launch {
            fetchGroups()
        }
    }

    suspend fun fetchTodos() {
        _todoResult.value = HomeResult.Loading
        try {
            val response = todoRepository.getTodos()
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.payload != null) {
                    _boardTodos.value = body.payload
                    _groupTodos.value = body.payload
                    _todoResult.value = HomeResult.Success
                } else {
                    _todoResult.value = HomeResult.Error("Görevler alınamadı")
                }
            } else {
                _todoResult.value = HomeResult.Error("Sunucu hatası: ${response.code()}")
            }
        } catch (e: Exception) {
            _todoResult.value = HomeResult.Error("Hata: ${e.message}")
        } finally {
            setIdle()
        }
    }



    suspend fun fetchGroups() {
        try {
            val response = groupRepository.getAllGroups()
            if (response.isSuccessful) {
                val body = response.body()
                if (body?.payload != null) {
                    _allGroups.value = body.payload
                } else {
                    Log.e("HomeViewModel", "Gruplar alınamadı")
                }
            } else {
                Log.e("HomeViewModel", "Sunucu hatası: ${response.code()}")
            }
        } catch (e: Exception) {
            Log.e("HomeViewModel", "Hata: ${e.message}")
        }
    }


    fun boardOnEvent(event: BoardEvent) {
        when (event) {
            is BoardEvent.Completed -> {
                viewModelScope.launch {
                    val todo = event.todo
                    try {
                        val response = todoRepository.setCheckStateTodo(todo.id, !todo.completed)
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body != null && body) {
                                _boardTodos.value = _boardTodos.value.map { item ->
                                    if (item.id == todo.id) {
                                        item.copy(completed = !todo.completed)
                                    } else item
                                }
                                _todoResult.value = HomeResult.Success
                            } else {
                                Log.e("HomeViewModel", "Hata: ${response.code()}")
                                _todoResult.value = HomeResult.Error("Hata: ${response.code()}")
                            }
                        } else {
                            Log.e("HomeViewModel", "Hata: ${response.code()}")
                            _todoResult.value = HomeResult.Error("Hata: ${response.code()}")
                        }
                    } catch (e: Exception) {
                        Log.e("HomeViewModel", "Hata: ${e.message}")
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                    }
                }
            }

            is BoardEvent.Delete -> {
                viewModelScope.launch {
                    val todo = event.todo
                    try {
                        val response = todoRepository.deleteTodo(todo.id)
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body != null && body) {
                                _boardTodos.value = _boardTodos.value.filter { it.id != todo.id }
                                _todoResult.value = HomeResult.Success
                            } else {
                                Log.e("HomeViewModel", "Hata: ${response.code()}")
                                _todoResult.value = HomeResult.Error("Hata: ${response.code()}")
                            }
                        } else {
                            Log.e("HomeViewModel", "Hata: ${response.code()}")
                            _todoResult.value = HomeResult.Error("Hata: ${response.code()}")
                        }
                    } catch (e: Exception) {
                        Log.e("HomeViewModel", "Hata: ${e.message}")
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                    }
                }
            }

            is BoardEvent.Edit -> {
                viewModelScope.launch {
                    val todo = event.todo
                    try {
                        val matchedGroup = _allGroups.value.find { it.groupName == todo.groupName }
                        if (matchedGroup != null) {
                            val todoRequest = TodoRequest(
                                title = _todoRequest.value?.title ?: todo.title,
                                content = _todoRequest.value?.content ?: todo.content,
                                priorityType = _todoRequest.value?.priorityType
                                    ?: todo.priorityType,
                                groupId = matchedGroup.id
                            )

                            val response = todoRepository.updateTodo(todo.id, todoRequest)
                            if (response.isSuccessful) {
                                val body = response.body()
                                if (body?.payload != null) {
                                    _boardTodos.value = _boardTodos.value.map { item ->
                                        if (item.id == body.payload!!.id) {
                                            item.copy(
                                                title = todoRequest.title,
                                                content = todoRequest.content,
                                                priorityType = todoRequest.priorityType,
                                                groupName = matchedGroup.groupName
                                            )
                                        } else item
                                    }
                                    _todoResult.value = HomeResult.Success
                                } else {
                                    Log.e("HomeViewModel", "Güncelleme başarısız")
                                    _todoResult.value = HomeResult.Error("Güncelleme başarısız")
                                }
                            } else {
                                Log.e("HomeViewModel", "Sunucu hatası: ${response.code()}")
                                _todoResult.value =
                                    HomeResult.Error("Sunucu hatası: ${response.code()}")
                            }
                        } else {
                            _todoResult.value = HomeResult.Error("Group bulunamadı")
                        }
                    } catch (e: Exception) {
                        Log.e("HomeViewModel", "Hata: ${e.message}")
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                    }
                }
            }

        }
    }

    fun groupOnEvent(event: GroupEvent) {
        when (event) {
            is GroupEvent.Add -> {
                viewModelScope.launch {
                    try {
                        _todoResult.value = HomeResult.Loading
                        val response = groupRepository.addGroup(GroupRequest(event.groupName))
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body?.payload != null) {
                                fetchGroups()
                                _todoResult.value = HomeResult.Success
                                setIdle()
                            } else {
                                _todoResult.value =
                                    HomeResult.Error("Sunucu hatası: ${response.code()}")
                                setIdle()
                            }
                        } else {
                            _todoResult.value =
                                HomeResult.Error("Sunucu hatası: ${response.code()}")
                            setIdle()
                        }
                    } catch (e: Exception) {
                        Log.e("HomeViewModel", "Hata: ${e.message}")
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                        setIdle()
                    }

                }
            }

            is GroupEvent.Delete -> {
                viewModelScope.launch {
                    try {
                        _todoResult.value = HomeResult.Loading
                        val response = groupRepository.deleteGroup(event.groupId)
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body != null && body) {
                                // Silinen grubu listeden çıkar
                                _allGroups.value =
                                    _allGroups.value.filter { it.id != event.groupId }
                                // Eğer seçili grup silindiyse null yap
                                if (_selectedGroup.value?.id == event.groupId) {
                                    _selectedGroup.value = null
                                    _groupTodos.value = emptyList()
                                }
                                _todoResult.value = HomeResult.Success
                            } else {
                                _todoResult.value =
                                    HomeResult.Error("Sunucu hatası: ${response.code()}")
                            }
                        } else {
                            _todoResult.value =
                                HomeResult.Error("Sunucu hatası: ${response.code()}")
                        }
                    } catch (e: Exception) {
                        Log.e("HomeViewModel", "Hata: ${e.message}")
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                    } finally {
                        setIdle()
                    }
                }
            }

            is GroupEvent.Edit -> {
                viewModelScope.launch {
                    try {
                        _todoResult.value = HomeResult.Loading
                        val response = groupRepository.updateGroup(
                            event.groupId,
                            GroupRequest(event.groupName)
                        )
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body?.payload != null) {
                                // Güncellenen grubu listede değiştir
                                _allGroups.value = _allGroups.value.map {
                                    if (it.id == event.groupId) it.copy(groupName = body.payload.groupName)
                                    else it
                                }
                                // Eğer seçili grup güncellendiyse güncelle
                                if (_selectedGroup.value?.id == event.groupId) {
                                    _selectedGroup.value = _selectedGroup.value?.copy(
                                        groupName = body.payload.groupName
                                    )
                                }
                                _todoResult.value = HomeResult.Success
                            } else {
                                _todoResult.value = HomeResult.Error("Güncelleme başarısız")
                            }
                        } else {
                            _todoResult.value =
                                HomeResult.Error("Sunucu hatası: ${response.code()}")
                        }
                    } catch (e: Exception) {
                        Log.e("HomeViewModel", "Hata: ${e.message}")
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                    } finally {
                        setIdle()
                    }
                }
            }

            is GroupEvent.SelectGroup -> {
                _selectedGroup.value = event.group
                viewModelScope.launch {
                    try {
                        _todoResult.value = HomeResult.Loading
                        val response = todoRepository.getTodoByGroupId(event.group.id)
                        if (response.isSuccessful) {
                            val body = response.body()
                            if (body?.payload != null) {
                                Log.e("HomeViewModel", "Payload: ${body.payload}")
                                _groupTodos.value = body.payload
                                _todoResult.value = HomeResult.Success
                            } else {
                                Log.e("HomeViewModel", "Payload alınamadı")
                                _todoResult.value = HomeResult.Error("Payload alınamadı")
                                _groupTodos.value = emptyList()

                            }
                        } else {
                            Log.e("HomeViewModel", "Sunucu hatası: ${response.code()}")
                            _todoResult.value =
                                HomeResult.Error("Sunucu hatası: ${response.code()}")
                            _groupTodos.value = emptyList()
                        }

                    } catch (e: Exception) {
                        _todoResult.value = HomeResult.Error("Hata: ${e.message}")
                    } finally {
                        setIdle()
                    }
                }
            }


        }
    }


    private fun setIdle() {
        _todoResult.value = HomeResult.Idle
    }

}