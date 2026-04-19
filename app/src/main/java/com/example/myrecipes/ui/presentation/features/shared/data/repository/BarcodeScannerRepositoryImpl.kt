package com.example.myrecipes.ui.presentation.features.shared.data.repository

import com.example.myrecipes.ui.presentation.features.shared.domain.repository.BarcodeScannerRepository
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

class BarcodeScannerRepositoryImpl @Inject constructor(
    private val scanner: GmsBarcodeScanner
): BarcodeScannerRepository {

    override fun startScanning(): Flow<String> {
        return callbackFlow {
            scanner.startScan()
                .addOnSuccessListener { barcode ->
                    launch {
                        barcode.rawValue?.let { safeRawValue ->
                            send(safeRawValue)
                        }
                    }
                }
                .addOnFailureListener {
                    it.printStackTrace()
                }
            awaitClose{}
        }
    }
}