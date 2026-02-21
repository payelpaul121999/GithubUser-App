package com.droid.ffdpboss.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droid.data.api.Api
import com.droid.data.model.modelGithub.UserItem
import com.droid.ffdpboss.auth.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class GithubUserViewModel(
    private val api: Api
) : ViewModel() {

   private val _state =
       MutableStateFlow<UiState<List<UserItem>>>(UiState.Loading)
    val state: StateFlow<UiState<List<UserItem>>> = _state
    fun searchUsers(query: String, page: Int = 1) {
        if (query.isBlank()) {
            _state.value = UiState.Error("Query cannot be empty")
            return
        }
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val response = api.searchUsers(
                    query = query,
                    page = page,
                    perPage = 20
                )
                if (response != null && response.items.isNotEmpty()) {
                    _state.value = UiState.Success(response.items)
                } else {
                    _state.value = UiState.Error("No users found")
                }
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Unknown Error")
            }
        }
    }

}