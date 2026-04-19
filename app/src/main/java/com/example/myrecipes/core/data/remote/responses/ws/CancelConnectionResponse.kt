package com.example.myrecipes.core.data.remote.responses.ws

import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class CancelConnectionResponse(
    @SerializedName("message")
    val message: String
): BaseModelResponse(Constants.TYPE_CANCEL_CONNECTION)
