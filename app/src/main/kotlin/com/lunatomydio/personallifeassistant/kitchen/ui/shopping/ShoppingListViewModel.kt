package com.lunatomydio.personallifeassistant.kitchen.ui.shopping

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShoppingListViewModel(
    private val repository: KitchenRepository
) : ViewModel() {

    val uiState =
        repository
            .observeShoppingList()
            .map { items ->
                ShoppingListUiState(
                    items = items,
                    isLoading = false
                )
            }
            .stateIn(
                scope = viewModelScope,
                started =
                    SharingStarted.WhileSubscribed(
                        5_000
                    ),
                initialValue =
                    ShoppingListUiState()
            )

    fun togglePurchased(
        item: ShoppingItem
    ) {
        viewModelScope.launch {
            repository
                .toggleShoppingItemPurchased(
                    item
                )
        }
    }

    fun restockKitchen(
        item: ShoppingItem
    ) {
        viewModelScope.launch {
            repository
                .restockKitchenFromShoppingItem(
                    item
                )
        }
    }

    fun deleteItem(
        item: ShoppingItem
    ) {
        viewModelScope.launch {
            repository
                .deleteShoppingItem(
                    item
                )
        }
    }

    fun clearPurchased() {
        viewModelScope.launch {
            repository
                .clearPurchasedShoppingItems()
        }
    }
}