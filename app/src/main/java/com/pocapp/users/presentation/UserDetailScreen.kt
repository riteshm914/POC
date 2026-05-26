package com.pocapp.users.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.pocapp.users.domain.model.User

@Composable
fun UserDetailScreen(user: User) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(12.dp)
    ) {
        UserImage(
            imgUrl = user.photo ?: ""
        )
        Text(
            user.name ?: "",
            style = MaterialTheme.typography.titleLarge,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        if (!user.username.isNullOrBlank()) {
            Spacer(Modifier.height(4.dp))
            Text(user.username, maxLines = 3, overflow = TextOverflow.Ellipsis)
        }
        Spacer(Modifier.height(4.dp))
        Text(user.company ?: "", style = MaterialTheme.typography.labelMedium)
        Text(user.email ?: "", style = MaterialTheme.typography.labelMedium)
        // user address
        UserAddress(user = user)
    }
}

@Composable
fun UserAddress(user: User) {
    val fullAddress = "${user.address}, ${user.state}, ${user.zip}, ${user.country}"
    Column() {
        Text(fullAddress, style = MaterialTheme.typography.labelSmall)
    }
}