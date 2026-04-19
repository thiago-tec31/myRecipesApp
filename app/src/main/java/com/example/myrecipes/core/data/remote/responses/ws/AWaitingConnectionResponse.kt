package com.example.myrecipes.core.data.remote.responses.ws

import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class AWaitingConnectionResponse(
    @SerializedName("message")
    val message: String
): BaseModelResponse(Constants.TYPE_AWAITING_CONNECTION)