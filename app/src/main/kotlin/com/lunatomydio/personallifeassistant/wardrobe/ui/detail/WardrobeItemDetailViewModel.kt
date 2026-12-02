package com.lunatomydio.personallifeassistant.wardrobe.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class WardrobeItemDetailViewModel(
    itemId: Long,
    repository: WardrobeRepository
) : ViewModel() {

    val uiState =
        repository
            .observeItem(itemId)
            .map { item ->
                WardrobeItemDetailUiState(
                    item = item,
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
                    WardrobeItemDetailUiState()
            )
}