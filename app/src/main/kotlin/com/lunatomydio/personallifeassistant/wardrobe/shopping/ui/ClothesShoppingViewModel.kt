package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.wardrobe.shopping.data.ClothesShoppingRepository
import com.lunatomydio.personallifeassistant.wardrobe.shopping.domain.ClothesShoppingItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ClothesShoppingViewModel(
    private val repository:
        ClothesShoppingRepository
) : ViewModel() {

    val uiState =
        repository
            .observeItems()
            .map { items ->
                ClothesShoppingUiState(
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
                    ClothesShoppingUiState()
            )

    fun togglePurchased(
        item: ClothesShoppingItem
    ) {
        viewModelScope.launch {
            repository.togglePurchased(
                item
            )
        }
    }

    fun addToWardrobe(
        item: ClothesShoppingItem
    ) {
        viewModelScope.launch {
            repository
                .addPurchasedItemToWardrobe(
                    item
                )
        }
    }

    fun deleteItem(
        item: ClothesShoppingItem
    ) {
        viewModelScope.launch {
            repository.deleteItem(
                item
            )
        }
    }

    fun clearPurchased() {
        viewModelScope.launch {
            repository.clearPurchased()
        }
    }
}