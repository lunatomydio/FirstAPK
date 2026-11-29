package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.math.round

class KitchenItemDetailViewModel(
    private val itemId: Long,
    private val repository:
        KitchenRepository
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
                started =
                    SharingStarted
                        .WhileSubscribed(
                            5_000
                        ),
                initialValue =
                    KitchenItemDetailUiState()
            )

    private val _isDeleted =
        MutableStateFlow(false)

    val isDeleted =
        _isDeleted.asStateFlow()

    fun increaseQuantity() {
        val item =
            uiState.value.item ?: return

        changeQuantity(
            item.unit.adjustmentStep
        )
    }

    fun decreaseQuantity() {
        val item =
            uiState.value.item ?: return

        changeQuantity(
            -item.unit.adjustmentStep
        )
    }

    private fun changeQuantity(
        amount: Double
    ) {
        val currentItem =
            uiState.value.item ?: return

        val rawQuantity =
            currentItem.quantity +
                amount

        val newQuantity =
            roundToTwoDecimals(
                rawQuantity
                    .coerceAtLeast(0.0)
            )

        if (
            newQuantity ==
            currentItem.quantity
        ) {
            return
        }

        viewModelScope.launch {
            repository.updateItem(
                currentItem.copy(
                    quantity =
                        newQuantity
                )
            )
        }
    }

    fun addToShoppingList() {
        viewModelScope.launch {
            repository
                .addKitchenItemToShoppingList(
                    itemId
                )
        }
    }

    fun deleteItem() {
        val currentItem =
            uiState.value.item ?: return

        viewModelScope.launch {
            repository.deleteItem(
                currentItem
            )

            _isDeleted.value = true
        }
    }

    private fun roundToTwoDecimals(
        value: Double
    ): Double {
        return round(
            value * 100.0
        ) / 100.0
    }
}