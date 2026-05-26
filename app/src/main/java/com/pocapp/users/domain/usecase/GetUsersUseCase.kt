package com.pocapp.users.domain.usecase

import com.pocapp.users.domain.repository.UsersRepository
import javax.inject.Inject

class GetUsersUseCase @Inject constructor(
    private val repo: UsersRepository
) {
    suspend operator fun invoke() = repo.getUsers()
}
