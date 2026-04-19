package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read

import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import javax.inject.Inject

interface ReadCloseQrcodeConnectionUseCase {
    suspend operator fun invoke()
}

class ReadCloseQrcodeConnectionUseCaseImpl @Inject constructor(
    private val readQrcodeRepository: ReadQrcodeRepository
): ReadCloseQrcodeConnectionUseCase {
    override suspend fun invoke() {
        readQrcodeRepository.closeConnection()
    }
}