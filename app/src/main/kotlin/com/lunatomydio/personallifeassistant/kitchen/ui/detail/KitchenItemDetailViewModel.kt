package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class KitchenItemDetailViewModel(
    private val itemId: Long,
    private val repository: KitchenRepository
) : ViewModel() {

    val uiState =
        repository
            .observeItem(itemId)
            .map { item ->
                KitchenItemDetailUiState(
                    item = item,
                    isLoading = false
                )
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = KitchenItemDetailUiState()
            )

    fun increaseQuantity() {
        changeQuantity(1.0)
    }

    fun decreaseQuantity() {
        changeQuantity(-1.0)
    }

    private fun changeQuantity(change: Double) {
        val currentItem = uiState.value.item ?: return

        val newQuantity =
            (currentItem.quantity + change)
                .coerceAtLeast(0.0)

        if (newQuantity == currentItem.quantity) {
            return
        }

        viewModelScope.launch {
            repository.updateItem(
                currentItem.copy(
                    quantity = newQuantity
                )
            )
        }
    }
}