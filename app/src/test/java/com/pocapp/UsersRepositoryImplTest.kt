package com.pocapp

import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import com.pocapp.users.data.mapper.UserMapperImpl
import com.pocapp.users.data.remote.UserApiService
import com.pocapp.users.data.remote.dto.UserDto
import com.pocapp.users.data.repository.UsersRepositoryImpl

@OptIn(ExperimentalCoroutinesApi::class)
class UsersRepositoryImplTest {
    @get:Rule val main = MainDispatcherRule()

    private val api = mockk<UserApiService>()
    private val mapper = UserMapperImpl()
    private val repo = UsersRepositoryImpl(api, mapper)

    @Test fun success_returns_users() = runTest {
        coEvery { api.getUsers() } returns listOf(UserDto(1,"abc","xyz",null,null, null, null, null, null, null, null))


        val result = repo.getUsers()
        assertThat(result.isSuccess).isTrue()
        val data = result.getOrThrow()
        assertThat(data).hasSize(1)
        assertThat(data.first().id).isEqualTo(1)
    }

    @Test fun failure_wraps_exception() = runTest {
        coEvery { api.getUsers() } throws RuntimeException("error")

        val result = repo.getUsers()
        assertThat(result.isFailure).isTrue()
        assertThat(result.exceptionOrNull()?.message).isEqualTo("error")
    }
}
