package com.droid.githubuserdetails.screen


import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.droid.ffdpboss.MediumText
import com.droid.ffdpboss.auth.GithubViewModel
import com.droid.ffdpboss.auth.UiState
import com.droid.data.model.modelGithub.GitHubEvent
import com.droid.ffdpboss.R
import com.droid.ffdpboss.ui.theme.tertiary
import org.koin.androidx.compose.getViewModel


/**This is for all github user information**/
@Composable
fun HomeScreenPage(
    navController: NavController,
    viewModel: GithubViewModel = getViewModel()
) {

    val lazyPagingItems = viewModel.events.collectAsLazyPagingItems()

    Scaffold() {
        val data = it
        LazyColumn {
            items(lazyPagingItems.itemCount) { index ->
                lazyPagingItems[index]?.let { event ->
                    GithubEventItem(event)
                }
            }

            lazyPagingItems.apply {
                when {
                    loadState.refresh is LoadState.Loading -> {
                        item {
                            Box(
                                modifier = Modifier.size(200.dp).padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                /*CircularProgressIndicator(
                                    modifier = Modifier.align(Alignment.Center)
                                )*/
                            }
                        }
                    }

                    loadState.append is LoadState.Loading -> {
                        item {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.align(Alignment.Center)
                                )
                            }
                        }
                    }

                    loadState.refresh is LoadState.Error -> {
                        val e = loadState.refresh as LoadState.Error
                        item {
                            Text("Error: ${e.error.message}")
                        }
                    }
                }
            }
        }
    }
}
/*@Composable
fun HomeScreenPage(
    navController: NavController,
    viewModel: GithubViewModel = getViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()
        when (state) {
            is UiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                  //  CircularProgressIndicator()
                }
            }
            is UiState.Success -> {
                val events = (state as UiState.Success).data
                Scaffold() {
                    Log.e("@@@ooo", "$state $it")
                        LazyColumn {
                            items(events) { event ->
                                GithubEventItem(event)
                            }
                        }

                }
            }
            is UiState.Error -> {
                val message = (state as UiState.Error).message
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = message)
                }
            }
        }
        LaunchedEffect(Unit) {
            viewModel.fetchEvents(6, 1)
        }

    }*/
@Composable
fun GithubEventItem(event: GitHubEvent) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            AsyncImage(
                modifier = Modifier
                    .padding(start = 4.dp)
                    .padding(vertical = 8.dp)
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp)),
                model = event.actor?.avatar_url,
                placeholder = painterResource(id = R.drawable.app_icon),
                contentDescription = ""
            )
            Text(
                text = event.type,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = event.repo?.name ?: "M",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = event.created_at,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun RowScope.homePageButton(
    index: Int,
    totalItemSize: Int,
    text: String,
    action: () -> Unit
) {
    val padding = if (index == 0) Modifier.padding(
        end = 2.dp
    ) else if (index == totalItemSize - 1) Modifier.padding(
        start = 2.dp
    ) else Modifier.padding(start = 2.dp, end = 2.dp)
    Box(
        modifier = padding
            .weight(1f)
            .background(color = tertiary, shape = RoundedCornerShape(4.dp))
            .clickable {
                action()
            },
        contentAlignment = Alignment.Center
    ) {
        MediumText(
            modifier = Modifier.padding(horizontal = 5.dp, vertical = 12.dp),
            text = text,
            color = Color.White,
            fontSize = 8.sp
        )
    }
}



