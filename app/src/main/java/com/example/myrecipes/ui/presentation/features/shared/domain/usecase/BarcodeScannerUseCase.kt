package com.example.myrecipes.ui.presentation.features.shared.domain.usecase

import com.example.myrecipes.core.util.FlowTask
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.BarcodeScannerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface BarcodeScannerUseCase {
    suspend fun invoke(parameters: Unit = Unit): Flow<String>
}

class BarcodeScannerUseCaseImpl @Inject constructor(
    private val barcodeScannerRepository: BarcodeScannerRepository
): BarcodeScannerUseCase, FlowTask<Unit, String>() {
    override suspend fun executeTaskFlow(parameters: Unit): Flow<String> {
        return barcodeScannerRepository.startScanning()
    }
}
