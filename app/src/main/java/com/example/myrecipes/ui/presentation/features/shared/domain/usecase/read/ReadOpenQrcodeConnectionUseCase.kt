package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read

import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import javax.inject.Inject

interface ReadOpenQrcodeConnectionUseCase {
    suspend operator fun invoke()
}

class ReadOpenQrcodeConnectionUseCaseImpl @Inject constructor(
    private val readQrcodeRepository: ReadQrcodeRepository
): ReadOpenQrcodeConnectionUseCase {
    override suspend fun invoke() {
        readQrcodeRepository.openConnection()
    }
}