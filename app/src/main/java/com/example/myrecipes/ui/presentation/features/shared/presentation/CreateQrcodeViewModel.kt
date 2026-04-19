package com.example.myrecipes.ui.presentation.features.shared.presentation

import android.graphics.Bitmap
import androidx.compose.runtime.mutableIntStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.core.data.remote.requests.ws.UserActionRequest
import com.example.myrecipes.core.data.remote.responses.ws.CancelConnectionResponse
import com.example.myrecipes.core.data.remote.responses.ws.ConnectionStatusResponse
import com.example.myrecipes.core.data.remote.responses.ws.ErrorMessageResponse
import com.example.myrecipes.core.data.remote.responses.ws.GenerateQrCodeResponse
import com.example.myrecipes.core.data.remote.responses.ws.QrCodeExpirationResponse
import com.example.myrecipes.core.data.remote.responses.ws.TimeRemainingResponse
import com.example.myrecipes.core.data.remote.responses.ws.UserConnectionResponse
import com.example.myrecipes.core.util.logging.logInfo
import com.example.myrecipes.ui.presentation.features.shared.domain.model.SocketEvent
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.CloseQrcodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.DecodeQrcodeUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.ObserveQrCodeEventsUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.ObserveQrCodeMessagesUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.OpenQrCodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.SendQrcodeMessageUseCase
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.CreateQrcodeEvents
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.CreateQrcodeEvents.OnActionButton
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.CreateQrcodeEvents.OnCloseConnection
import com.example.myrecipes.ui.presentation.features.shared.presentation.events.CreateQrcodeEvents.OnOpenConnection
import com.example.myrecipes.ui.presentation.features.shared.presentation.state.CreateQrcodeState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateQrcodeViewModel @Inject constructor(
    private val decodeQrcodeUseCase: DecodeQrcodeUseCase,
    private val openQrCodeConnectionUseCase: OpenQrCodeConnectionUseCase,
    private val closeQrCodeConnectionUseCase: CloseQrcodeConnectionUseCase,
    private val sendQrcodeMessageUseCase: SendQrcodeMessageUseCase,
    private val observerQrCodeEventsUseCase: ObserveQrCodeEventsUseCase,
    private val observeQrCodeMessagesUseCase: ObserveQrCodeMessagesUseCase
): ViewModel() {

    private val _contentState = MutableStateFlow<UiState>(UiState.DisplayingQrCode)
    val contentState = _contentState.asStateFlow()

    private val _uiState = MutableStateFlow(CreateQrcodeState())
    val uiState = _uiState.asStateFlow()

    var duration = mutableIntStateOf(60)
        private set

    init {
        observerSocketEvents()
        observerSocketMessages()
    }

    fun event(event: CreateQrcodeEvents) {
        when(event) {
            is OnOpenConnection -> {
                openConnection()
            }
            is OnCloseConnection -> {
                updateUiState(backHandlerState = false, messageResponse = "Operação Cancelada!")
                closeConnection()
            }
            is OnActionButton -> {
                sendMessageToWebsocket(event.action)
            }
        }
    }

    private fun openConnection() {
        viewModelScope.launch {
            openQrCodeConnectionUseCase.invoke()
        }
    }

    private fun closeConnection() {
        viewModelScope.launch {
            closeQrCodeConnectionUseCase.invoke(
                CloseQrcodeConnectionUseCase.Parameters(
                    UserActionRequest(
                        action = false,
                        userToConnectionId = "",
                        cancelOperation = true
                    )
                )
            )
        }
    }

    private fun sendMessageToWebsocket(action: Boolean) {
        val userActionRequest = UserActionRequest(
            action = action,
            userToConnectionId = _uiState.value.userToConnectionId,
        )
        viewModelScope.launch {
            sendQrcodeMessageUseCase
                .invoke(SendQrcodeMessageUseCase.Parameters(userActionRequest))
        }
    }

    private fun updateUiState(
        messageResponse: String? = null,
        isLoading: Boolean? = null,
        loadingMessage: String? = null,
        errorMessage: String? = null,
        qrcodeBase64Bitmap: Bitmap? = null,
        userName: String? = null,
        userToConnectId: String? = null,
        backHandlerState: Boolean? = null
    ) {
        _uiState.update { currentState ->
            currentState.copy(
                messageResponse = messageResponse ?: currentState.messageResponse,
                isLoading = isLoading ?: currentState.isLoading,
                loadingMessage = loadingMessage ?: currentState.loadingMessage,
                errorMessage = errorMessage ?: currentState.errorMessage,
                qrcodeBase64Bitmap = qrcodeBase64Bitmap ?: currentState.qrcodeBase64Bitmap,
                userToConnectionId = userToConnectId ?: currentState.userToConnectionId,
                userName = userName ?: currentState.userName,
                backHandlerState = backHandlerState ?: currentState.backHandlerState
            )
        }
    }

    private fun observerSocketMessages() {
        viewModelScope.launch {
            observeQrCodeMessagesUseCase.invoke().collect { baseModelResponse ->
                when(baseModelResponse) {
                    is GenerateQrCodeResponse -> {
                        val qrcodeBase64 = baseModelResponse.qrcodeBase64
                        decodeBase64(qrcodeBase64)
                    }

                    is ErrorMessageResponse -> {
                        updateUiState(errorMessage = baseModelResponse.message)
                        _contentState.emit(UiState.DisplayingError)
                    }

                    is TimeRemainingResponse -> {
                        duration.intValue = baseModelResponse.duration
                    }

                    is QrCodeExpirationResponse -> {
                        updateUiState(
                            backHandlerState = false,
                            messageResponse = baseModelResponse.message
                        )
                    }

                    is UserConnectionResponse -> {
                        updateUiState(isLoading = true, loadingMessage = "Recebendo requisição! Aguarde...")
                        delay(1000)
                        updateUiState(userName = baseModelResponse.name, userToConnectId = baseModelResponse.userToConnectId)
                        _contentState.emit(UiState.AwaitingConnectionConfirmation)
                        delay(1000)
                        updateUiState(isLoading = false, loadingMessage = null)
                    }

                    is ConnectionStatusResponse -> {
                        updateUiState(isLoading = true, loadingMessage = "Enviando requisição! Aguarde...")
                        delay(1000)
                        updateUiState(messageResponse = baseModelResponse.message)
                        if (baseModelResponse.connectionAccept) {
                            _contentState.emit(UiState.ProcessingAcceptedConnection)
                        } else {
                            _contentState.emit(UiState.ProcessingRecusedConnection)
                        }
                        delay(1000)
                        updateUiState(isLoading = false, loadingMessage = null)
                    }

                    is CancelConnectionResponse -> {
                        updateUiState(
                            backHandlerState = false,
                            messageResponse = baseModelResponse.message
                        )
                    }

                }
            }
        }
    }

    private fun observerSocketEvents() {
        viewModelScope.launch {
            observerQrCodeEventsUseCase.invoke().collect { event ->
                when(event) {
                    is SocketEvent.ConnectionOpened -> {
                        logInfo("CREATE_QRCODE_WS", "Conexão Aberta!")
                    }
                    is SocketEvent.ConnectionClosed -> {
                        logInfo("CREATE_QRCODE_WS", "Conexão Fechada!")
                    }
                    is SocketEvent.ConnectionError -> {
                        logInfo("CREATE_QRCODE_WS", "Conexão com erro!")
                    }
                    is SocketEvent.RetryingToConnect -> {
                        logInfo("CREATE_QRCODE_WS", "Tentando reconectar")
                    }
                }

            }
        }
    }

    private fun decodeBase64(qrcodeBase64: String) {
        viewModelScope.launch {
            val bitmap = decodeQrcodeUseCase.invoke(DecodeQrcodeUseCase.Parameters(
                qrcodeBase64
            ))
            updateUiState(qrcodeBase64Bitmap = bitmap)
        }
    }
}

sealed class UiState {
    data object DisplayingQrCode: UiState()
    data object ProcessingAcceptedConnection: UiState()
    data object ProcessingRecusedConnection: UiState()
    data object DisplayingError: UiState()
    data object AwaitingConnectionConfirmation: UiState()
}