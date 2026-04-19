package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import javax.inject.Inject

interface ReadSendQrcodeMessagesUseCase {
    suspend operator fun invoke(parameters: Parameters)
    data class Parameters(val baseModelResponse: BaseModelResponse)
}

class ReadSendQrcodeMessagesUseCaseImpl @Inject constructor(
    private val readQrcodeRepository: ReadQrcodeRepository
): ReadSendQrcodeMessagesUseCase {
    override suspend fun invoke(parameters: ReadSendQrcodeMessagesUseCase.Parameters) {
        readQrcodeRepository.sendMessage(parameters.baseModelResponse)
    }
}