package com.example.myrecipes.core.data.remote.requests.http

import com.google.gson.annotations.SerializedName

data class AddIngredientsRequest(
    @SerializedName("name")
    val name: String,
    @SerializedName("quantity")
    val quantity: String
)
