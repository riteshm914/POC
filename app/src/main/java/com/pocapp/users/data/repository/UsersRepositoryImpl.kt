package com.pocapp.users.data.repository

import com.pocapp.users.data.mapper.UserMapper
import com.pocapp.users.data.remote.UserApiService
import com.pocapp.users.domain.model.User
import com.pocapp.users.domain.repository.UsersRepository
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UsersRepositoryImpl @Inject constructor(
    private val api: UserApiService,
    private val mapper: UserMapper
) : UsersRepository {
    override suspend fun getUsers(): Result<List<User>> = withContext(Dispatchers.IO) {
        runCatching {
            val dto = api.getUsers()
            mapper.toDomain(dto)
        }
    }
}
