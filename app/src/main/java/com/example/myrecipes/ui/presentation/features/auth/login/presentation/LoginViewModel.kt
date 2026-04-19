package com.example.myrecipes.ui.presentation.features.auth.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.core.sideeffects.SideEffect
import com.example.myrecipes.core.util.Constants
import com.example.myrecipes.core.util.extensions.observeState
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.AuthUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.LoginInputValidationType
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.LoginUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.SaveUserDataUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.ValidateLoginInputUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.presentation.state.LoginUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val saveUserDataUseCase: SaveUserDataUseCase,
    private val validateLoginInputUseCase: ValidateLoginInputUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffectChannel = Channel<SideEffect>(capacity = Channel.BUFFERED)
    val sideEffectFlow = _sideEffectChannel.receiveAsFlow()

    fun onEvent(event: LoginEvent) {
        when(event){
            is LoginEvent.OnEmailChanged -> {
                _uiState.update { it.copy(emailValue = event.value) }
                checkInputValidation()
            }
            is LoginEvent.OnPasswordChanged -> {
                _uiState.update { it.copy(passwordValue = event.value) }
                checkInputValidation()
            }
            LoginEvent.OnToggleVisualTransformationPassword -> {
                _uiState.update { it.copy(isPasswordShown = !it.isPasswordShown) }
            }
            LoginEvent.OnLoginClick -> onLoginClick()
        }
    }

    private fun onLoginClick() {
        viewModelScope.launch {
            loginUseCase.invoke(
                parameters = LoginUseCase.Parameters(
                    AuthUserRequestModel(
                        email = _uiState.value.emailValue.trim(),
                        password = _uiState.value.passwordValue.trim()
                    )
                )
            ).observeState(
                onLoading = {
                    _uiState.update {
                        it.copy(
                            isLoading = true
                        )
                    }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessageLoginProcess = error.message.toString()
                        )
                    }
                },
                onSuccess = { response ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isSuccessfullyLoggedIn = response.isSuccessful
                        )
                    }
                    _sideEffectChannel.send(SideEffect.ShowToast(response.message.toString()))
                    saveLocalStorageUserData(response.token.toString(), response.userName.toString())
                }
            )
        }
    }

    private fun checkInputValidation() {
        val validationResult = validateLoginInputUseCase(
            email = _uiState.value.emailValue,
            password = _uiState.value.passwordValue
        )
        processInputValidationType(validationResult)
    }

    private fun processInputValidationType(type: LoginInputValidationType) {
        _uiState.update {
            when(type) {
                LoginInputValidationType.EmptyField -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.EMPTY_FIELD,
                        isInputValue = false
                    )
                }

                LoginInputValidationType.NoEmail -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.INVALID_EMAIL,
                        isInputValue = false
                    )
                }

                LoginInputValidationType.Valid -> {
                    it.copy(
                        errorMessageInput = null,
                        isInputValue = true
                    )
                }
            }
        }
    }

    private suspend fun saveLocalStorageUserData(token: String, userName: String) {
        saveUserDataUseCase.invoke(SaveUserDataUseCase.Parameters(
            token = token,
            userName = userName
        )).observeState(
            onLoading = {/*NO-OP*/ },
            onFailure = {/*NO-OP*/ },
            onSuccess = {/*NO-OP*/ }
        )
    }
}