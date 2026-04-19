package com.example.myrecipes.ui.presentation.features.shared.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.BarcodeScannerUseCase
import com.example.myrecipes.ui.presentation.features.shared.presentation.state.ReadQrcodeState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReadQrcodeViewModel @Inject constructor(
    private val barcodeScannerUseCase: BarcodeScannerUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(ReadQrcodeState())
    val uiState = _uiState.asStateFlow()

    fun startScanning() {
        viewModelScope.launch {
            barcodeScannerUseCase.invoke().collect { result ->
               if (result.isNotBlank()) {
                   _uiState.update { _uiState.value.copy(barcodeResult = result) }
               }
            }
        }
    }
}