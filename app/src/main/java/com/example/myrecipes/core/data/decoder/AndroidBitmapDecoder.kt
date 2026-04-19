package com.example.myrecipes.core.data.decoder

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.util.Base64
import com.example.myrecipes.core.util.logging.logError

interface AndroidBitmapDecoder {
    fun decode(base64String: String): Bitmap?
}

class AndroidBitmapDecoderImpl: AndroidBitmapDecoder {

    override fun decode(base64String: String): Bitmap? {
        return try {
            val imagesBytes = Base64.decode(base64String, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(imagesBytes, 0, imagesBytes.size)
        } catch (e: IllegalArgumentException) {
            logError("AndroidBitmapDecoderImpl", "Base64 invalido")
            null
        } catch (e: OutOfMemoryError) {
            logError("AndroidBitmapDecoderImpl", "Imagem muito grande para decodificar")
            null
        } catch (e: IllegalArgumentException) {
            logError("AndroidBitmapDecoderImpl", "Erro ao decodificar imagem: ${e.message}")
            null
        }
    }
}