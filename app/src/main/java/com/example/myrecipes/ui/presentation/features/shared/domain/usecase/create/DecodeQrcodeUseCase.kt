package com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create

import android.graphics.Bitmap
import com.example.myrecipes.core.data.decoder.AndroidBitmapDecoder
import com.example.myrecipes.core.util.DispatcherProvider
import kotlinx.coroutines.withContext
import javax.inject.Inject

interface DecodeQrcodeUseCase {
    suspend operator fun invoke(parameters: Parameters): Bitmap?
    data class Parameters(val qrCodeBase64: String)
}

class DecodeQrcodeUseCaseImpl @Inject constructor(
    private val androidBitmapDecoder: AndroidBitmapDecoder,
    private val dispatcherProvider: DispatcherProvider
): DecodeQrcodeUseCase {
    override suspend fun invoke(parameters: DecodeQrcodeUseCase.Parameters): Bitmap? {
        return withContext(dispatcherProvider.io()) {
            androidBitmapDecoder.decode(parameters.qrCodeBase64)
        }
    }
}