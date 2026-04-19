package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create

import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import javax.inject.Inject

interface OpenQrCodeConnectionUseCase {
    suspend operator fun invoke()
}

class OpenQrCodeConnectionUseCaseImpl @Inject constructor(
    private val createQrcodeRepository: CreateQrcodeRepository
): OpenQrCodeConnectionUseCase {
    override suspend fun invoke() {
        createQrcodeRepository.openConnection()
    }
}