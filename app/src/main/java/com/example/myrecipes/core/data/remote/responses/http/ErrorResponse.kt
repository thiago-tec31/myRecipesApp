package com.example.myrecipes.core.data.remote.responses.http

import com.google.gson.annotations.SerializedName

data class ErrorResponse(
    @SerializedName("httpCode")
    val httpCode : Int,
    @SerializedName("message")
    val message : String,
)