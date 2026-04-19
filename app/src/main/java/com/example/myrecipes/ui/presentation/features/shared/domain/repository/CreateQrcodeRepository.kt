package com.example.myrecipes.ui.presentation.features.shared.domain.repository

import com.example.myrecipes.core.data.remote.requests.ws.UserActionRequest
import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import kotlinx.coroutines.flow.Flow

interface CreateQrcodeRepository {
    val socketEvents: Flow<SocketEvent>
    val baseModel: Flow<BaseModelResponse>

    suspend fun openConnection()
    suspend fun closeConnection(userActionRequest: UserActionRequest)
    suspend fun sendMessage(baseModelResponse: BaseModelResponse)
}