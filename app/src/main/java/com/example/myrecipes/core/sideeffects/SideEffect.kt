package com.example.myrecipes.core.sideeffects

sealed interface SideEffect {
    data class ShowToast(val message: String) : SideEffect
}