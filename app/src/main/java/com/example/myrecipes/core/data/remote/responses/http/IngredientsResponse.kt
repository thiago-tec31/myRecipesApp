package com.example.myrecipes.core.data.remote.responses.http

import com.google.gson.annotations.SerializedName

data class IngredientsResponse(
    @SerializedName("id")
    val id: String,
    @SerializedName("name")
    val name: String,
    @SerializedName("quantity")
    val quantity: String
)
