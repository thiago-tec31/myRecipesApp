package com.example.myrecipes.core.data.remote.responses.ws

import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class TimeRemainingResponse(
    @SerializedName("duration")
    val duration: Int
): BaseModelResponse(Constants.TYPE_TIME_REMAINING)