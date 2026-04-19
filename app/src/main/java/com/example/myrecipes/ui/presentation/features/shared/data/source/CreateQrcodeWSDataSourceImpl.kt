package com.example.myrecipes.ui.presentation.features.shared.data.source

import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.data.remote.authenticatedWebSocket
import com.example.myrecipes.core.data.remote.requests.ws.UserActionRequest
import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.core.data.remote.responses.ws.CancelConnectionResponse
import com.example.myrecipes.core.data.remote.responses.ws.ConnectionStatusResponse
import com.example.myrecipes.core.data.remote.responses.ws.ErrorMessageResponse
import com.example.myrecipes.core.data.remote.responses.ws.GenerateQrCodeResponse
import com.example.myrecipes.core.data.remote.responses.ws.QrCodeExpirationResponse
import com.example.myrecipes.core.data.remote.responses.ws.TimeRemainingResponse
import com.example.myrecipes.core.data.remote.responses.ws.UserConnectionResponse
import com.example.myrecipes.core.util.Constants
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.logging.logError
import com.example.myrecipes.core.util.logging.logInfo
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.source.CreateQrcodeWSDataSource
import com.google.gson.Gson
import com.google.gson.JsonParser
import io.ktor.client.HttpClient
import io.ktor.websocket.DefaultWebSocketSession
import io.ktor.websocket.Frame
import io.ktor.websocket.close
import io.ktor.websocket.readText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.consumeEach
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import javax.inject.Inject

class CreateQrcodeWSDataSourceImpl @Inject constructor(
    private val localDataSource: DataStoreLocalDataSource,
    private val dispatcherProvider: DispatcherProvider,
    private val client: HttpClient,
    private val gson: Gson
): CreateQrcodeWSDataSource {

    private val _socketEventChannel: Channel<SocketEvent> = Channel()
    private val _baseModelChannel: Channel<BaseModelResponse> = Channel()

    private var webSocketSession: DefaultWebSocketSession? = null
    private var socketConnectJob: Job? = null

    private val scope = CoroutineScope(dispatcherProvider.io() + Job())

    override val socketEvents: Flow<SocketEvent>
        get() = _socketEventChannel.receiveAsFlow().flowOn(dispatcherProvider.io())
    override val baseModel: Flow<BaseModelResponse>
        get() = _baseModelChannel.receiveAsFlow().flowOn(dispatcherProvider.io())

    override suspend fun openConnection() {
        socketConnectJob?.cancel()
        socketConnectJob = scope.launch {
            try {
                client.authenticatedWebSocket(
                    localDataSource = localDataSource,
                    endPoint = "create-qrcode",
                ) {
                    webSocketSession = this
                    _socketEventChannel.send(SocketEvent.ConnectionOpened)
                    val messageReceived = launch { observerSocketMessage() }
                    messageReceived.join()
                }
            } catch (e: Exception) {
                logError("CreateQrcodeWSDataSourceImpl", "Erro ao abrir conexão websocket")
                _socketEventChannel.send(SocketEvent.ConnectionError(e))
            }
        }
    }

    override suspend fun closeConnection(userActionRequest: UserActionRequest) {
        socketConnectJob?.cancel()
        socketConnectJob = null
        CoroutineScope(dispatcherProvider.io()).launch {
            try {
                sendMessage(userActionRequest)
                webSocketSession?.close()
                webSocketSession = null
            } catch (e: Exception) {
                logError("CreateQrcodeWSDataSourceImpl", "Erro ao fechar conexão websocket")
                _socketEventChannel.send(SocketEvent.ConnectionError(e))
            } finally {
                _socketEventChannel.send(SocketEvent.ConnectionClosed(null))
                logInfo("CreateQrcodeWSDataSourceImpl", "Conexão fechada com sucesso")
            }
        }
    }

    override suspend fun sendMessage(baseModelResponse: BaseModelResponse) {
        if (webSocketSession?.isActive == true) {
            val message = gson.toJson(baseModelResponse)
            webSocketSession?.send(Frame.Text(message))
        } else {
            logInfo(
                "CreateQrcodeWSDataSourceImpl",
                "tentativa de enviar mensagem com sessão inativa"
            )
        }
    }

    private suspend fun observerSocketMessage() {
        webSocketSession?.incoming?.consumeEach { frame ->
            if (frame is Frame.Text) {
                try {
                    val message = frame.readText()
                    val jsonObject = JsonParser.parseString(message).asJsonObject

                    val type = when(jsonObject.get("type").asString) {
                        Constants.TYPE_TIME_REMAINING -> TimeRemainingResponse::class.java
                        Constants.TYPE_ERROR_MESSAGE -> ErrorMessageResponse::class.java
                        Constants.TYPE_QRCODE_GENERATED -> GenerateQrCodeResponse::class.java
                        Constants.TYPE_CONNECTION_STATUS -> ConnectionStatusResponse::class.java
                        Constants.TYPE_USERS_CONNECTIONS -> UserConnectionResponse::class.java
                        Constants.TYPE_CANCEL_CONNECTION -> CancelConnectionResponse::class.java
                        Constants.TYPE_QRCODE_EXPIRATION_MESSAGE -> QrCodeExpirationResponse::class.java
                        else -> BaseModelResponse::class.java
                    }

                    val baseModelResponse = gson.fromJson(message, type)
                    _baseModelChannel.send(baseModelResponse)

                } catch (e: Exception) {
                    logError("CreateQrcodeWSDataSourceImpl", "Erro ao receber mensagens websocket")
                    _socketEventChannel.send(SocketEvent.ConnectionError(e))
                }
            }
        }
    }


}