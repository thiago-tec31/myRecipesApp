package com.example.myrecipes.core.data.remote.responses.ws

import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class GenerateQrCodeResponse(
    @SerializedName("userId")
    val userId: String,
    @SerializedName("qrCodeBase64")
    val qrcodeBase64: String
): BaseModelResponse(Constants.TYPE_QRCODE_GENERATED)
