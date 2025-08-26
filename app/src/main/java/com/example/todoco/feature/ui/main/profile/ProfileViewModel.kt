package com.example.todoco.feature.ui.main.profile


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoco.data.datastore.TokenDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val tokenDataStore: TokenDataStore
) : ViewModel() {

    fun logout() {
        viewModelScope.launch {
            tokenDataStore.clearAllTokens()
        }
    }
}
