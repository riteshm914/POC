package com.pocapp.users.navigation

sealed class Routes(val route: String) {

    data object Users : Routes("users")

    data object UserDetails : Routes("user_details")
}