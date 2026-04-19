package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ReadObserverQrcodeEventsUseCase {
    suspend operator fun invoke(): Flow<SocketEvent>
}

class ReadObserverQrcodeEventsUseCaseImpl @Inject constructor(
    private val readQrcodeRepository: ReadQrcodeRepository
): ReadObserverQrcodeEventsUseCase {
    override suspend fun invoke(): Flow<SocketEvent> {
        return readQrcodeRepository.socketEvents
    }
}