package com.example.myrecipes.core.data.remote.requests.ws

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class UserActionRequest(
    @SerializedName("action")
    val action: Boolean,
    @SerializedName("userToConnectionId")
    val userToConnectionId: String? = null,
    @SerializedName("cancelOperation")
    val cancelOperation: Boolean = false
): BaseModelResponse(Constants.TYPE_USER_ACTION)