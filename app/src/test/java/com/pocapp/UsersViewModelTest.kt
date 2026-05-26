package com.pocapp

import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import com.pocapp.users.domain.model.User
import com.pocapp.users.domain.repository.UsersRepository
import com.pocapp.users.domain.usecase.GetUsersUseCase
import com.pocapp.users.presentation.UsersViewModel
import com.pocapp.users.presentation.UiState
import io.mockk.coEvery
import io.mockk.mockk

@OptIn(ExperimentalCoroutinesApi::class)
class UsersViewModelTest {
    @get:Rule val main = MainDispatcherRule()

    @Test fun loadUsers_success_updates_state() = runTest {
        val repo = mockk<UsersRepository>()
        coEvery { repo.getUsers() } returns Result.success(
            listOf(User(1, null, null, null, null, null, null, null, null, null, null))
        )
        val userCase = GetUsersUseCase(repo)
        val userViewModel = UsersViewModel(userCase)

        userViewModel.loadUsers()
        advanceUntilIdle()

        val state = userViewModel.state.value
        assertThat(state is UiState.Data<List<User>>).isTrue()
        val data = (state as UiState.Data<List<User>>).data
        assertThat(data.first().id).isEqualTo(1)
        assertThat(data.first().name).isNotEqualTo("XYZ")
    }

    @Test fun loadUsers_failure_updates_state() = runTest {
        val repo = mockk<UsersRepository>()
        coEvery { repo.getUsers() } returns Result.failure(
            RuntimeException("error"))

        val userCase = GetUsersUseCase(repo)
        val userViewModel = UsersViewModel(userCase)
        userViewModel.loadUsers()
        advanceUntilIdle()

        val state = userViewModel.state.value
        assertThat(state is UiState.Error).isTrue()
        assertThat((state as UiState.Error).message).isEqualTo("error")
    }
}
