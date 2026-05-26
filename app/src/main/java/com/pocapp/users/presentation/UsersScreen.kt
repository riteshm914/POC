package com.pocapp.users.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.pocapp.users.domain.model.User

@Composable
fun UsersScreen(
    vm: UsersViewModel = hiltViewModel(),
    onUserClick: (User) -> Unit
) {

    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadUsers()
    }

    Scaffold { innerPadding ->

        when (state) {

            is UiState.Idle -> {}

            is UiState.Loading -> {

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {

                    CircularProgressIndicator()
                }
            }

            is UiState.Error -> {

                Text(
                    text = (state as UiState.Error).message,
                    modifier = Modifier.padding(innerPadding)
                )
            }

            is UiState.Data -> {

                UsersList(
                    list = (state as UiState.Data<List<User>>).data,
                    onItemClick = onUserClick,
                    modifier = Modifier.padding(innerPadding)
                )
            }
        }
    }
}

@Composable
private fun UsersList(
    list: List<User>,
    onItemClick: (User) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(12.dp)
    ) {

        items(list) { user ->

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)
                    .clickable {

                        onItemClick(user)
                    }
            ) {

                Column(
                    modifier = Modifier.padding(12.dp)
                ) {

                    UserImage(
                        imgUrl = user.photo ?: ""
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = user.name ?: "",
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    if (!user.username.isNullOrBlank()) {

                        Spacer(Modifier.height(4.dp))

                        Text(
                            text = user.username,
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = user.country ?: "",
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
}