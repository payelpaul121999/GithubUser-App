package com.droid.ffdpboss.screen

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.droid.data.model.modelGithub.UserItem

@Composable
fun DetailsScreen(navController: NavController,) {
// 1. Get the current backstack entry
    val navBackStackEntry = navController.currentBackStackEntry
    val args = navBackStackEntry?.arguments

    // 2. Reconstruct the User object from the strings
    val user = if (args != null) {
        UserItem(
            login = args.getString("login") ?: "",
            id = args.getLong("id"),
            avatar_url =android.net.Uri.decode(args.getString("avatar_url") ?: "") /*args.getString("avatar_url") ?: "No Found"*/,
            type = args.getString("type") ?: "",
            score = args.getFloat("score").toDouble()
        )
    } else {
        null
    }
    if (user == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("User data not available")
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Log.e("@@@Type","${user.type} ${user.login} ${user.avatar_url}")
        AsyncImage(
            model = user.avatar_url,
            contentDescription = "This is user image",
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = user.login,
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Type: ${user.type}"
        )
    }
}