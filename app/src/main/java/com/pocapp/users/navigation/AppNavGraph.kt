package com.pocapp.users.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.pocapp.users.domain.model.User
import com.pocapp.users.presentation.UserDetailScreen
import com.pocapp.users.presentation.UsersScreen

@Composable
fun AppNavGraph() {


    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Users.route
    ) {

        composable(Routes.Users.route) {

            UsersScreen(
                onUserClick = { user ->

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("user", user)

                    navController.navigate(
                        Routes.UserDetails.route
                    )
                }
            )
        }

        composable(Routes.UserDetails.route) {

            val user =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<User>("user")

            user?.let { it1 -> UserDetailScreen(user = it1) }
        }
    }
}