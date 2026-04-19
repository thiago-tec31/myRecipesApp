package com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.core.sideeffects.SideEffect
import com.example.myrecipes.core.util.extensions.observeState
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase.GetUsersConnectionsUseCase
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase.RemoveConnectionUseCase
import com.example.myrecipes.ui.presentation.features.users.usersconnections.presentation.state.UsersConnectionState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsersConnectionsViewModel @Inject constructor(
    private val getUsersConnectionsUseCase: GetUsersConnectionsUseCase,
    private val removeConnectionUseCase: RemoveConnectionUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(UsersConnectionState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffectChannel = Channel<SideEffect>(capacity = Channel.BUFFERED)
    val sideEffectChannel = _sideEffectChannel.receiveAsFlow()

    init {
        fetchData()
    }

    fun event(event: UsersConnectionEvent) {
        when(event) {
            is UsersConnectionEvent.OnShowDialog -> {
                _uiState.update { it.copy(dialogState = true) }
            }
            is UsersConnectionEvent.OnDismissDialog -> {
                _uiState.update { it.copy(dialogState = false) }
            }
            is UsersConnectionEvent.OnRemoveConnection -> {
                removeConnection(event.userId)
                _uiState.update { it.copy(dialogState = false) }
            }
        }
    }

    private fun fetchData() {
        viewModelScope.launch {
            getUsersConnectionsUseCase.invoke().observeState(
                onLoading = {
                    _uiState.update { it.copy(isLoading = true) }
                },
                onEmpty = {
                    _uiState.update { it.copy(isLoading = false, isEmpty = true) }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(isLoading = false, isEmpty = false, errorMessage = error.message)
                    }
                },
                onSuccess = { users ->
                    _uiState.update { it.copy(isLoading = false, isEmpty = false, users = users) }
                }
            )
        }
    }

    private fun removeConnection(userId: String) {
        viewModelScope.launch {
            removeConnectionUseCase.invoke(
                RemoveConnectionUseCase.Parameters(userId)
            ).observeState(
                onLoading = {
                    _uiState.update { it.copy(isLoading = true) }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(isLoading = false, isEmpty = false, errorMessage = error.message)
                    }
                },
                onSuccess = { response ->
                    val updateResults = _uiState.value.users.filter { userResponseModel ->
                        userResponseModel.id != userId
                    }
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isEmpty = updateResults.isEmpty(),
                            users = updateResults
                        )
                    }
                    _sideEffectChannel.send(SideEffect.ShowToast(response.message))
                }
            )
        }
    }

}