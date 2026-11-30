package com.lunatomydio.personallifeassistant.wardrobe.ui.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class WardrobeInventoryViewModel(
    private val repository: WardrobeRepository
) : ViewModel() {

    val uiState =
        repository
            .observeWardrobe()
            .map { items ->
                WardrobeInventoryUiState(
                    items = items,
                    isLoading = false
                )
            }
            .stateIn(
                scope = viewModelScope,
                started =
                    SharingStarted.WhileSubscribed(
                        stopTimeoutMillis = 5_000
                    ),
                initialValue =
                    WardrobeInventoryUiState()
            )
}