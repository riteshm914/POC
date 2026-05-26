package com.pocapp.users.domain.repository

import com.pocapp.users.domain.model.User

interface UsersRepository {
    suspend fun getUsers(): Result<List<User>>
}
