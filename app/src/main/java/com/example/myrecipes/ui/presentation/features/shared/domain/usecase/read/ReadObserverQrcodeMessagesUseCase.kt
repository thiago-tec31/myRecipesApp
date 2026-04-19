package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ReadObserverQrcodeMessagesUseCase {
    suspend operator fun invoke(): Flow<BaseModelResponse>
}

class ReadObserverQrcodeMessagesUseCaseImpl @Inject constructor(
    private val readQrcodeRepository: ReadQrcodeRepository
): ReadObserverQrcodeMessagesUseCase {
    override suspend fun invoke(): Flow<BaseModelResponse> {
        return readQrcodeRepository.baseModel
    }
}