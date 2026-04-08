package com.example.myapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.UserRepository
import com.example.myapplication.domain.model.Resource
import com.example.myapplication.domain.usecase.GetUserUseCse
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCse
) : ViewModel() {

    val stateFlow: StateFlow<UserUiState> =
        getUserUseCase(2)
            .map { resource ->
                when (resource) {
                    is Resource.Success -> UserUiState(user = resource.data)
                    is Resource.Error -> UserUiState(error = resource.message)
                    is Resource.Loading -> UserUiState(isLoading = true)
                }
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = UserUiState(isLoading = true)
            )
}