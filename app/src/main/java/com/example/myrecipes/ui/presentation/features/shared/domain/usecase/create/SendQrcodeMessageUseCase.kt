package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create

import com.example.myrecipes.core.data.remote.requests.ws.UserActionRequest
import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import javax.inject.Inject

interface SendQrcodeMessageUseCase {
    suspend operator fun invoke(parameters: Parameters)
    data class Parameters(val baseModelResponse: BaseModelResponse)
}

class SendQrcodeMessageUseCaseImpl @Inject constructor(
    private val createQrcodeRepository: CreateQrcodeRepository
): SendQrcodeMessageUseCase {
    override suspend fun invoke(parameters: SendQrcodeMessageUseCase.Parameters) {
        createQrcodeRepository.sendMessage(parameters.baseModelResponse)
    }
}