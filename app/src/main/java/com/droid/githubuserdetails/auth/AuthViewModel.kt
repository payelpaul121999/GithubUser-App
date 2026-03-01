package com.droid.ffdpboss.auth

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.droid.data.api.Api
import com.droid.ffdpboss.data.DataPreferences
import com.droid.data.model.modelGithub.GitHubEvent
import com.droid.githubuserdetails.paging.GithubPagingSource
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val api: Api,
    private val dataPreferences: DataPreferences
) : ViewModel() {
    fun onLogOut() = callbackFlow {
        dataPreferences.clearAll()
        trySend(true)
        awaitClose {
            close()
        }
    }


}
sealed class UiState<out T> {
    object Loading : UiState<Nothing>()
    data class Success<T>(val data: T) : UiState<T>()
    data class Error(val message: String) : UiState<Nothing>()
}

class GithubViewModel(
    private val api: Api
) : ViewModel() {
    val events = Pager(
        config = PagingConfig(
            pageSize = 20,
            enablePlaceholders = false
        ),
        pagingSourceFactory = { GithubPagingSource(api) }
    ).flow.cachedIn(viewModelScope)
   /* private val _state =
        MutableStateFlow<UiState<List<GitHubEvent>>>(UiState.Loading)
    val state: StateFlow<UiState<List<GitHubEvent>>> = _state
    fun fetchEvents(perPage: Int = 10, page: Int = 1) {
        viewModelScope.launch {
            _state.value = UiState.Loading
            try {
                val response = api.getEvents(perPage, page)
                _state.value = UiState.Success(response!!)
            } catch (e: Exception) {
                _state.value = UiState.Error(e.message ?: "Unknown Error")
            }
        }
    }*/

}