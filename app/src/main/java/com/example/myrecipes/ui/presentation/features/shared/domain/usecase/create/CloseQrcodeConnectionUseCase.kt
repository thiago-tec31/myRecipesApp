package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create

import com.example.myrecipes.core.data.remote.requests.ws.UserActionRequest
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import javax.inject.Inject

interface CloseQrcodeConnectionUseCase {
    suspend operator fun invoke(parameters: Parameters)
    data class Parameters(val userActionRequest: UserActionRequest)
}

class CloseQrcodeConnectionUseCaseImpl @Inject constructor(
    private val createQrcodeRepository: CreateQrcodeRepository
): CloseQrcodeConnectionUseCase {
    override suspend fun invoke(parameters: CloseQrcodeConnectionUseCase.Parameters) {
        createQrcodeRepository.closeConnection(parameters.userActionRequest)
    }
}