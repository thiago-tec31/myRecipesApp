package com.example.myrecipes.core.data.remote.responses.ws

import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class UserConnectionResponse(
    @SerializedName("name")
    val name: String,
    @SerializedName("userToConnectId")
    val userToConnectId: String
): BaseModelResponse(Constants.TYPE_USERS_CONNECTIONS)