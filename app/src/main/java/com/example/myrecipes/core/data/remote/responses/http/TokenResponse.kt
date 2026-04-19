package com.example.myrecipes.core.data.remote.responses.http

import com.google.gson.annotations.SerializedName

data class TokenResponse(
    @SerializedName("isSuccessful")
    val isSuccessful: Boolean,
    @SerializedName("message")
    val message: String,
    @SerializedName("token")
    val token: String,
    @SerializedName("userName")
    val userName: String
)
