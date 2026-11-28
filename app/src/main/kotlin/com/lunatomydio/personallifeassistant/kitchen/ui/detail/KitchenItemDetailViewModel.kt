package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KitchenItemDetailViewModel(
    private val itemId: Long,
    private val repository: KitchenRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(KitchenItemDetailUiState())

    val uiState: StateFlow<KitchenItemDetailUiState> =
        _uiState.asStateFlow()

    init {
        loadItem()
    }

    private fun loadItem() {
        viewModelScope.launch {
            val item = repository.getItem(itemId)

            _uiState.value =
                KitchenItemDetailUiState(
                    item = item,
                    isLoading = false
                )
        }
    }
}