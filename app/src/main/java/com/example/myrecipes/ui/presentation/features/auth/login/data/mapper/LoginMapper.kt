package com.example.myrecipes.ui.presentation.features.auth.login.data.mapper

import com.example.myrecipes.core.data.remote.requests.http.AuthUserRequest
import com.example.myrecipes.core.data.remote.responses.http.TokenResponse
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.AuthUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.TokenResponseModel

fun AuthUserRequestModel.toAuthUserRequest(): AuthUserRequest {
    return AuthUserRequest(email, password)
}

fun TokenResponse.toTokenResponseModel(): TokenResponseModel {
    return TokenResponseModel(isSuccessful, message, token, userName)
}