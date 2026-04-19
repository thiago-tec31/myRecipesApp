package com.example.myrecipes.core.data.remote.requests.ws

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.core.util.Constants
import com.google.gson.annotations.SerializedName

data class SendQrCodeRequest(
    @SerializedName("qrcode")
    val qrcode: String
): BaseModelResponse(Constants.TYPE_SEND_QRCODE)