package com.droid.ffdpboss.screen

import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.droid.data.model.modelGithub.UserItem
import com.droid.ffdpboss.auth.UiState
import com.droid.ffdpboss.screen.reuseablecard.AppTextField
import com.droid.ffdpboss.screen.reuseablecard.UserCard
import com.droid.ffdpboss.viewmodel.GithubUserViewModel
import org.koin.androidx.compose.getViewModel

@Composable
fun SearchResultScreen(navController: NavController, viewModel: GithubUserViewModel = getViewModel()) {

    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) {
    }
    var username by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val error = if (username.isBlank()) "Username required" else null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        AppTextField(
            value = username,
            onValueChange = { username = it },
            label = "Enter GitHub Username",
            errorMessage = error
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                focusManager.clearFocus()
                if (username.isBlank()) {
                    isError = true
                } else {
                    viewModel.searchUsers(username)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Search")
        }
        Box {
            when (state) {
                is UiState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                       // CircularProgressIndicator()
                    }
                }
                is UiState.Success -> {
                    val users = state as UiState.Success<List<UserItem>>
                   LazyColumn {
                    items(users.data) { user ->
                        UserCard(user){
                            val encodedUrl = Uri.encode(user.avatar_url)
                            val route = "details/${user.login}/${user.id}/$encodedUrl/${user.type}/${user.score}"
                            navController.navigate(route)
                        }
                    }
                }
            }
            is UiState.Error -> {
            val message = (state as UiState.Error).message
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(message)
            }
        }
        }
        }

    }
}
