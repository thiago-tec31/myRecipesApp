package com.example.myrecipes.core.data.remote

import com.example.myrecipes.BuildConfig
import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.util.logging.logInfo
import io.ktor.client.HttpClient
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession
import io.ktor.client.plugins.websocket.ws
import io.ktor.client.request.bearerAuth
import io.ktor.http.takeFrom
import kotlinx.coroutines.flow.firstOrNull

suspend fun HttpClient.authenticatedWebSocket(
    localDataSource: DataStoreLocalDataSource,
    endPoint: String,
    block: suspend DefaultClientWebSocketSession.() -> Unit
) {
    val token = localDataSource.getData().firstOrNull()?.token

    token?.let { safeToken ->
        this.ws({
            url.takeFrom("${BuildConfig.BASE_WEBSOCKET_CONNECTION}$endPoint")
            bearerAuth(safeToken)
        }) {
            block()
        }
    }?: run {
        logInfo("WEBSOCKET", "Token não encontrado")
    }
}