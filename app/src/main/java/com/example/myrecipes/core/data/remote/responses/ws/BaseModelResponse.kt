package com.example.myrecipes.core.data.remote.responses.ws

import com.google.gson.annotations.SerializedName

abstract class BaseModelResponse(@SerializedName("type") val type: String)