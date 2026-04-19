package com.example.myrecipes.ui.presentation.features.auth.register.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.core.sideeffects.SideEffect
import com.example.myrecipes.core.util.Constants
import com.example.myrecipes.core.util.extensions.observeState
import com.example.myrecipes.core.util.extensions.toFormattedPhoneNumber
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.AddUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.RegisterInputValidationType
import com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase.RegisterUserUseCase
import com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase.ValidateRegisterInputUseCase
import com.example.myrecipes.ui.presentation.features.auth.register.presentation.state.RegisterUserState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterUserViewModel @Inject constructor(
    private val registerUserUseCase: RegisterUserUseCase,
    private val validateRegisterInputUseCase: ValidateRegisterInputUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterUserState())
    val uiState = _uiState.asStateFlow()

    private val _sideEffectChannel = Channel<SideEffect>(capacity = Channel.BUFFERED)
    val sideEffectChannel = _sideEffectChannel.receiveAsFlow()

    fun onEvent(event: RegisterUseEvent) {
        when(event) {
            is RegisterUseEvent.OnRegisterClick -> onRegisterClick()
        }
    }

    fun onNameInputChange(newValue: String) {
        _uiState.update { it.copy(nameValue = newValue) }
        checkInputValidation()
    }

    fun onEmailInputChange(newValue: String) {
        _uiState.update { it.copy(emailValue = newValue) }
        checkInputValidation()
    }

    fun onPhoneNumberInputChange(newValue: String) {
        _uiState.update { it.copy(phoneValue = newValue) }
        checkInputValidation()
    }

    fun onPasswordInputChange(newValue: String) {
        _uiState.update { it.copy(passwordValue = newValue) }
        checkInputValidation()
    }

    fun onPasswordRepeatedInputChange(newValue: String) {
        _uiState.update { it.copy(passwordRepeatedValue = newValue) }
        checkInputValidation()
    }

    fun onToggleVisualTransformationPassword() {
        _uiState.update { it.copy(isPasswordShow = !it.isPasswordShow) }
    }

    fun onToggleVisualTransformationPasswordRepeated() {
        _uiState.update { it.copy(isPasswordRepeatedShow = !it.isPasswordRepeatedShow) }
    }

    private fun onRegisterClick() {
        viewModelScope.launch {
            registerUserUseCase.invoke(
                parameters = RegisterUserUseCase.Parameters(
                    AddUserRequestModel(
                        name = _uiState.value.nameValue.trim(),
                        email = _uiState.value.emailValue.trim(),
                        phone = _uiState.value.phoneValue.toFormattedPhoneNumber(),
                        password = _uiState.value.passwordValue.trim()
                    )
                )
            ).observeState(
                onLoading = {
                    _uiState.update { it.copy(isLoading = true) }
                },
                onFailure = { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessageRegisterProcess = error.message.toString()
                        )
                    }
                },
                onSuccess = { response ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            isSuccessfullyRegistered = response.isSuccessful
                        )
                    }
                    _sideEffectChannel.send(SideEffect.ShowToast(response.message))
                }
            )
        }
    }

    private fun checkInputValidation() {
        val validationResult = validateRegisterInputUseCase.invoke(
            name = _uiState.value.nameValue,
            email = _uiState.value.emailValue,
            phone = _uiState.value.phoneValue,
            password = _uiState.value.passwordValue,
            passwordRepeated = _uiState.value.passwordRepeatedValue
        )
        processInputValidationType(validationResult)
    }

    private fun processInputValidationType(type: RegisterInputValidationType) {
        _uiState.update {
            when(type) {
                RegisterInputValidationType.EmptyField -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.EMPTY_FIELD,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.NoEmail -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.INVALID_EMAIL,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.PasswordTooShort -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.PASSWORD_TOO_SHORT,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.PasswordsDoNotMatch -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.PASSWORDS_DO_NOT_MATCH,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.PasswordUpperCaseMissing -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.PASSWORD_UPPERCASE_MISSING,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.PasswordSpecialCharMissing -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.PASSWORD_SPECIAL_CHAR_MISSING,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.PasswordNumberMissing -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.PASSWORD_NUMBER_MISSING,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.PhoneNumberInvalid -> {
                    it.copy(
                        errorMessageInput = Constants.ValidationAuthMessages.PHONE_NUMBER_INVALID,
                        isInputValid = false
                    )
                }
                RegisterInputValidationType.Valid -> {
                    it.copy(
                        errorMessageInput = null,
                        isInputValid = true
                    )
                }
            }
        }
    }

}