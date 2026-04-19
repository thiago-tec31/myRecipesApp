package com.example.myrecipes.ui.presentation.features.recipes.search.presentation

import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipes.core.util.extensions.observeState
import com.example.myrecipes.ui.presentation.features.recipes.search.domain.usecase.SearchRecipeUseCase
import com.example.myrecipes.ui.presentation.features.recipes.search.presentation.state.SearchRecipesState
import com.example.myrecipes.ui.presentation.features.recipes.search.presentation.state.SearchState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.mapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchRecipesViewModel @Inject constructor(
    private val searchRecipeUseCase: SearchRecipeUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(SearchRecipesState())
    val uiState = _uiState.asStateFlow()

    @OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
    private val searchState = snapshotFlow { uiState.value.queryTextState.text }
        .debounce(500)
        .mapLatest {
            if (it.isBlank()) {
                SearchState.Empty
            } else {
                SearchState.Query(it.toString())
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = SearchState.Empty
        )

    fun onEvent(event: SearchRecipesEvent) {
        when (event) {
            SearchRecipesEvent.OnObserverSearch -> { observerSearch() }
        }
    }

    private fun observerSearch() {
        viewModelScope.launch {
            searchState.collectLatest { searchState ->
                when (searchState) {
                    is SearchState.Empty -> {
                        _uiState.update {
                            it.copy(
                                searchIsEmpty = true,
                                recipes = emptyList(),
                                isEmpty = false,
                                isLoading = false,
                                errorMessage = null
                            )
                        }
                    }
                    is SearchState.Query -> {
                        fetchData(searchState.query)
                    }
                }
            }
        }
    }

    private fun fetchData(query: String) {
        viewModelScope.launch {
            searchRecipeUseCase.invoke(SearchRecipeUseCase.Parameters(query))
                .observeState(
                    onLoading = {
                        _uiState.update { it.copy(isLoading = true) }
                    },
                    onEmpty = {
                        _uiState.update { it.copy(isLoading = false, isEmpty = true) }
                    },
                    onFailure = { error ->
                        _uiState.update { it.copy(isLoading = false, isEmpty = false, errorMessage = error.message) }
                    },
                    onSuccess = { recipes ->
                        _uiState.update { it.copy(isLoading = false, isEmpty = false, recipes = recipes) }
                    }
                )
        }
    }
}
