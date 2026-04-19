package com.example.myrecipes.ui.presentation.features.shared.data.repository

import com.example.myrecipes.core.data.remote.requests.ws.UserActionRequest
import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import com.example.myrecipes.ui.presentation.features.shared.domain.source.CreateQrcodeWSDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class CreateQrcodeRepositoryImpl @Inject constructor(
    private val remoteDataSource: CreateQrcodeWSDataSource,
    private val dispatcherProvider: DispatcherProvider
): CreateQrcodeRepository {

    override val socketEvents: Flow<SocketEvent>
        get() = remoteDataSource.socketEvents
    override val baseModel: Flow<BaseModelResponse>
        get() = remoteDataSource.baseModel

    override suspend fun openConnection() {
        withContext(dispatcherProvider.io()) {
            remoteDataSource.openConnection()
        }
    }

    override suspend fun closeConnection(userActionRequest: UserActionRequest) {
        withContext(dispatcherProvider.io()) {
            remoteDataSource.closeConnection(userActionRequest)
        }
    }

    override suspend fun sendMessage(baseModelResponse: BaseModelResponse) {
        withContext(dispatcherProvider.io()) {
            remoteDataSource.sendMessage(baseModelResponse)
        }
    }
}