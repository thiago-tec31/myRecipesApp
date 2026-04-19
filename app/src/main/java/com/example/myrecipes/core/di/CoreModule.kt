package com.example.myrecipes.core.di

import com.example.myrecipes.core.data.decoder.AndroidBitmapDecoder
import com.example.myrecipes.core.data.decoder.AndroidBitmapDecoderImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CoreModule {

    @Provides
    @Singleton
    fun provideAndroidBitmapDecoder(): AndroidBitmapDecoder {
        return AndroidBitmapDecoderImpl()
    }
}