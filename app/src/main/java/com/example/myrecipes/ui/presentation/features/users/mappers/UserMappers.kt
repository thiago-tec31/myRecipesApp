package com.example.myrecipes.ui.presentation.features.users.mappers

import com.example.myrecipes.core.data.remote.responses.http.UserResponse
import com.example.myrecipes.core.domain.model.UserResponseModel

fun UserResponse.toUserResponseModel(): UserResponseModel = UserResponseModel(id, name, email, phone, createAt)

fun List<UserResponse>.toUserResponseModelList(): List<UserResponseModel> = map { it.toUserResponseModel() }