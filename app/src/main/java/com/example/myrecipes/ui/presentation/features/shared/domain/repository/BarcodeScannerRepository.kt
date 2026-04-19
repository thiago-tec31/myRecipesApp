package com.example.myrecipes.ui.presentation.features.shared.domain.repository

import kotlinx.coroutines.flow.Flow

interface BarcodeScannerRepository {
    fun startScanning(): Flow<String>
}