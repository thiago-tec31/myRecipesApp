package com.example.myrecipes.ui.presentation.features.shared.presentation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Timelapse
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.myrecipes.core.data.remote.requests.ws.SendQrCodeRequest
import com.example.myrecipes.core.data.remote.responses.ws.AWaitingConnectionResponse
import com.example.myrecipes.core.data.remote.responses.ws.BaseModelResponse
import com.example.myrecipes.core.data.remote.responses.ws.ConnectionStatusResponse
import com.example.myrecipes.core.data.remote.responses.ws.ErrorMessageResponse
import com.example.myrecipes.core.util.logging.logInfo
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadCloseQrcodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadObserverQrcodeEventsUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadObserverQrcodeMessagesUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadOpenQrcodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadSendQrcodeMessagesUseCase
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.WebsocketsUpdatesEvents
import com.example.myrecipes.ui.presentation.features.shared.presentation.state.WebSocketsUpdatesState
import com.example.myrecipes.ui.presentation.navigation.screens.HomeScreens
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WebsocketUpdatesViewModel @Inject constructor(
    private val readOpenQrcodeConnectionUseCase: ReadOpenQrcodeConnectionUseCase,
    private val readCloseQrcodeConnectionUseCase: ReadCloseQrcodeConnectionUseCase,
    private val readSendQrcodeMessagesUseCase: ReadSendQrcodeMessagesUseCase,
    private val readObserveQrCodeEventsUseCase: ReadObserverQrcodeEventsUseCase,
    private val readObserveQrCodeMessagesUseCase: ReadObserverQrcodeMessagesUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _uiState = MutableStateFlow(WebSocketsUpdatesState())
    val uiState = _uiState.asStateFlow()

    val args = savedStateHandle.toRoute<HomeScreens.WebSocketUpdateScreen>()

    init {
        observerSocketEvents()
        observerSocketMessages()
    }

    fun onEvent(event: WebsocketsUpdatesEvents) {
        when(event) {
            is WebsocketsUpdatesEvents.OnOpenConnection -> {
                openConnection()
            }
            is WebsocketsUpdatesEvents.OnCloseConnection -> {
                closeConnection()
            }
        }
    }

    private fun openConnection() {
        viewModelScope.launch {
            readOpenQrcodeConnectionUseCase.invoke()
        }
    }

    private fun closeConnection() {
        viewModelScope.launch {
            readCloseQrcodeConnectionUseCase.invoke()
        }
    }

    private fun sendMessageToWebSocket(baseModelResponse: BaseModelResponse) {
        viewModelScope.launch {
            readSendQrcodeMessagesUseCase.invoke(
                ReadSendQrcodeMessagesUseCase.Parameters(
                    baseModelResponse
                )
            )
        }
    }

    private fun observerSocketEvents() {
        viewModelScope.launch {
            readObserveQrCodeEventsUseCase.invoke().collect { event ->
                when(event) {
                    is SocketEvent.ConnectionOpened -> {
                        logInfo("READ_QRCODE_WS", "Conexão Aberta!")
                        val sendQrcodeRequest = SendQrCodeRequest(args.qrCode.toString())
                        sendMessageToWebSocket(sendQrcodeRequest)
                    }
                    is SocketEvent.ConnectionClosed -> {
                        logInfo("READ_QRCODE_WS", "Conexão Fechada!")
                    }
                    is SocketEvent.ConnectionError -> {
                        logInfo("READ_QRCODE_WS", "Conexão com erro!")
                    }
                    is SocketEvent.RetryingToConnect -> {
                        logInfo("READ_QRCODE_WS", "Tentando reconectar")
                    }
                }
            }
        }
    }

    private fun observerSocketMessages() {
        viewModelScope.launch {
            readObserveQrCodeMessagesUseCase.invoke().collect { baseModelResponse ->
                when(baseModelResponse) {
                    is AWaitingConnectionResponse -> {
                        updateUiState(
                            message = baseModelResponse.message,
                            imageVector = Icons.Outlined.Timelapse
                        )
                    }
                    is ErrorMessageResponse -> {
                        updateUiState(
                            errorMessage = baseModelResponse.message,
                            imageVector = Icons.Outlined.ErrorOutline
                        )
                    }
                    is ConnectionStatusResponse -> {
                        updateUiState(isLoading = true)
                        delay(1000)
                        updateUiState(
                            message = baseModelResponse.message,
                            connectionState = true,
                            imageVector = if (baseModelResponse.connectionAccept)
                                Icons.Outlined.CheckCircleOutline else Icons.Outlined.ErrorOutline
                        )
                        delay(1000)
                        updateUiState(isLoading = false)
                    }
                }
            }
        }
    }

    private fun updateUiState(
        message: String? = null,
        imageVector: ImageVector? = null,
        connectionState: Boolean? = null,
        isLoading: Boolean? = null,
        errorMessage: String? = null
    ) {
        _uiState.update { currentState ->
            currentState.copy(
                message = message ?: currentState.message,
                imageVector = imageVector ?: currentState.imageVector,
                connectionState = connectionState ?: currentState.connectionState,
                isLoading = isLoading ?: currentState.isLoading,
                errorMessage = errorMessage ?: currentState.errorMessage
            )
        }
    }
}