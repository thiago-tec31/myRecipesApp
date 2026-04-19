package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create

import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface ObserveQrCodeEventsUseCase {
    operator fun invoke(): Flow<SocketEvent>
}

class ObserveQrCodeEventsUseCaseImpl @Inject constructor(
    private val createQrcodeRepository: CreateQrcodeRepository
): ObserveQrCodeEventsUseCase {
    override operator fun invoke(): Flow<SocketEvent> {
        return createQrcodeRepository.socketEvents
    }
}