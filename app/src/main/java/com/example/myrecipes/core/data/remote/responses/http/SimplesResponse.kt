package com.example.myrecipes.core.data.remote.responses.http

import com.google.gson.annotations.SerializedName

data class SimplesResponse(
    @SerializedName("isSuccessful")
    val isSuccessful: Boolean,
    @SerializedName("message")
    val message: String
)
