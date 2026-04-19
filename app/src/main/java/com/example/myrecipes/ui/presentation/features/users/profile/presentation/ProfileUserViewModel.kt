package com.example.myrecipes.ui.presentation.features.users.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.core.util.extensions.observeState
import com.example.myrecipes.ui.presentation.features.users.profile.domain.usecases.GetUserProfileUseCase
import com.example.myrecipes.ui.presentation.features.users.profile.presentation.state.ProfileUserState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileUserViewModel @Inject constructor(
    private val getUserProfileUseCase: GetUserProfileUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(ProfileUserState())
    val uiState = _uiState.asStateFlow()

    init {
        fetchData()
    }

    private fun fetchData() {
        viewModelScope.launch {
            getUserProfileUseCase.invoke()
                .observeState(
                    onLoading = {
                        _uiState.update { it.copy(isLoading = true) }
                    },
                    onFailure = { error ->
                        _uiState.update { it.copy(isLoading = false, errorMessage = error.message) }
                    },
                    onSuccess = { users ->
                        _uiState.update { it.copy(isLoading = false, users = users) }
                    }
                )
        }
    }

}