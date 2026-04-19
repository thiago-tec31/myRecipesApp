package com.example.myrecipes.core.data.remote.responses.ws

import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class ConnectionStatusResponse(
    @SerializedName("connectionAccept")
    val connectionAccept: Boolean,
    @SerializedName("message")
    val message: String
): BaseModelResponse(Constants.TYPE_CONNECTION_STATUS)