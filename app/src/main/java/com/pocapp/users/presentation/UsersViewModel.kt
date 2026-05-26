package com.pocapp.users.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.pocapp.users.domain.model.User
import com.pocapp.users.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val getUsers: GetUsersUseCase
) : ViewModel() {
    private val _state = MutableStateFlow<UiState<List<User>>>(UiState.Idle)
    val state: StateFlow<UiState<List<User>>> = _state

    fun loadUsers() {
        _state.value = UiState.Loading
        viewModelScope.launch {
            val r = getUsers()
            _state.value = r.fold(
                onSuccess = { UiState.Data(it) },
                onFailure = { UiState.Error(it.message ?: "error") }
            )
        }
    }
}
