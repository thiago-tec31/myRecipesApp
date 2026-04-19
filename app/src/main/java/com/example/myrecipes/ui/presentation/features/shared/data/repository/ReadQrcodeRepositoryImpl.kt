package com.example.myrecipes.ui.presentation.features.shared.data.repository

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import com.example.myrecipes.ui.presentation.features.shared.domain.source.ReadQrcodeWSDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ReadQrcodeRepositoryImpl @Inject constructor(
    private val remoteDataSource: ReadQrcodeWSDataSource,
    private val dispatcherProvider: DispatcherProvider
): ReadQrcodeRepository {

    override val socketEvents: Flow<SocketEvent>
        get() = remoteDataSource.socketEvents

    override val baseModel: Flow<BaseModelResponse>
        get() = remoteDataSource.baseModel

    override suspend fun openConnection() {
        withContext(dispatcherProvider.io()) {
            remoteDataSource.openConnection()
        }
    }

    override suspend fun closeConnection() {
        withContext(dispatcherProvider.io()) {
            remoteDataSource.closeConnection()
        }
    }

    override suspend fun sendMessage(baseModelResponse: BaseModelResponse) {
        withContext(dispatcherProvider.io()) {
            remoteDataSource.sendMessage(baseModelResponse)
        }
    }

}