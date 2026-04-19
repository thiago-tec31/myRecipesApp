package com.example.myrecipes.ui.presentation.features.shared.di

import android.content.Context
import com.example.myrecipes.ui.presentation.features.shared.data.repository.BarcodeScannerRepositoryImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.BarcodeScannerRepository
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.BarcodeScannerUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.BarcodeScannerUseCaseImpl
import com.google.mlkit.vision.barcode.common.Barcode
import com.google.mlkit.vision.codescanner.GmsBarcodeScanner
import com.google.mlkit.vision.codescanner.GmsBarcodeScannerOptions
import com.google.mlkit.vision.codescanner.GmsBarcodeScanning
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SharedRecipesModule {

    @Provides
    @Singleton
    fun provideBarcodeOptions(): GmsBarcodeScannerOptions {
        return GmsBarcodeScannerOptions.Builder()
            .setBarcodeFormats(Barcode.FORMAT_ALL_FORMATS)
            .build()
    }

    @Provides
    @Singleton
    fun provideBarcodeScanner(
        @ApplicationContext context: Context,
        options: GmsBarcodeScannerOptions
    ): GmsBarcodeScanner {
        return GmsBarcodeScanning.getClient(context, options)
    }

    @Provides
    @Singleton
    fun provideBarcodeScannerRepository(
        scanner: GmsBarcodeScanner
    ): BarcodeScannerRepository {
        return BarcodeScannerRepositoryImpl(scanner)
    }

    @Provides
    @Singleton
    fun provideBarcodeUseCase(
        repository: BarcodeScannerRepository
    ): BarcodeScannerUseCase {
        return BarcodeScannerUseCaseImpl(repository)
    }
}