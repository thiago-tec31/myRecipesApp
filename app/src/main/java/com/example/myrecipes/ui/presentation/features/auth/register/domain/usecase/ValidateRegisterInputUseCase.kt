package com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase

import com.example.myrecipes.core.util.extensions.containsNumber
import com.example.myrecipes.core.util.extensions.containsSpecialChar
import com.example.myrecipes.core.util.extensions.containsUpperCase
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.RegisterInputValidationType

interface ValidateRegisterInputUseCase {
    operator fun invoke(name: String, email: String, password: String, phone: String, passwordRepeated: String): RegisterInputValidationType
}

class ValidateRegisterInputUseCaseImpl: ValidateRegisterInputUseCase {
    override fun invoke(
        name: String,
        email: String,
        password: String,
        phone: String,
        passwordRepeated: String
    ): RegisterInputValidationType {
        if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty() || passwordRepeated.isEmpty()) {
            return RegisterInputValidationType.EmptyField
        }
        if ("@" !in email) {
            return RegisterInputValidationType.NoEmail
        }
        if (password != passwordRepeated) {
            return RegisterInputValidationType.PasswordsDoNotMatch
        }
        if (password.count() < 8) {
            return RegisterInputValidationType.PasswordTooShort
        }
        if (phone.count() < 11) {
            return RegisterInputValidationType.PhoneNumberInvalid
        }
        if (!password.containsNumber()) {
            return RegisterInputValidationType.PasswordNumberMissing
        }
        if (!password.containsUpperCase()) {
            return RegisterInputValidationType.PasswordUpperCaseMissing
        }
        if (!password.containsSpecialChar()) {
            return RegisterInputValidationType.PasswordSpecialCharMissing
        }
        return RegisterInputValidationType.Valid
    }
}