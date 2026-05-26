package com.pocapp

import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Test
import com.pocapp.users.domain.model.User
import com.pocapp.users.domain.repository.UsersRepository
import com.pocapp.users.domain.usecase.GetUsersUseCase
import io.mockk.coEvery
import io.mockk.mockk

@OptIn(ExperimentalCoroutinesApi::class)
class GetUsersUseCaseTest {
    @Test fun delegates_to_repository() = runTest {

        val repo = mockk<UsersRepository>()
        coEvery { repo.getUsers() } returns Result.success(
            listOf(User(1,"abc", "xyz", null, null, null, null, null, null, null, null))
        )
        val uc = GetUsersUseCase(repo)

        val res = uc()
        assertThat(res.isSuccess).isTrue()
        assertThat(res.getOrThrow().first().name).isEqualTo("abc")
    }
}
