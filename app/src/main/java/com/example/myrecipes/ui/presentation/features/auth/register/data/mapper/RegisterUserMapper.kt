package com.example.myrecipes.ui.presentation.features.auth.register.data.mapper

import com.example.myrecipes.core.data.remote.requests.http.AddUserRequest
import com.example.myrecipes.core.data.remote.responses.http.SimplesResponse
import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.AddUserRequestModel

fun AddUserRequestModel.toAddUserRequest(): AddUserRequest {
    return AddUserRequest(name = name, email = email, password = password, phone = phone)
}

fun SimplesResponse.toSimpleResponseModel(): SimpleResponseModel {
    return SimpleResponseModel(isSuccessful = isSuccessful, message = message)
}