package com.example.myrecipes.core.data.remote

import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.logging.logInfo
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject

class AccessTokenInterceptor @Inject constructor(
    private val localDataSource: DataStoreLocalDataSource,
    private val dispatcherProvider: DispatcherProvider
) : Interceptor {

    companion object {
        const val TOKEN_TYPE = "Bearer"
        const val HEADER_AUTHORIZATION = "Authorization"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val data = try {
            runBlocking(dispatcherProvider.io()) {
                localDataSource.getData().firstOrNull()
            }
        } catch (e: Exception) {
            logInfo("INTERCEPTOR", "Token não encontrado")
            null
        }

        val request = chain.request().newBuilder()

        data?.token?.let { token ->
            request.header(HEADER_AUTHORIZATION, "$TOKEN_TYPE $token")
        } ?: run {
            logInfo("INTERCEPTOR", "Token não encontrado")
        }

        return chain.proceed(request.build())
    }
}