package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create

import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveQrCodeMessagesUseCase {
    operator fun invoke(): Flow<BaseModelResponse>
}

class ObserveQrCodeMessagesUseCaseImpl @Inject constructor(
    private val createQrcodeRepository: CreateQrcodeRepository
): ObserveQrCodeMessagesUseCase {
    override fun invoke(): Flow<BaseModelResponse> {
        return createQrcodeRepository.baseModel
    }
}