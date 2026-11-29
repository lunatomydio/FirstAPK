package com.lunatomydio.personallifeassistant.kitchen.ui.shopping

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlin.math.round

enum class ShoppingFilter {
    ALL,
    TO_BUY,
    PURCHASED
}


class ShoppingListViewModel(
    private val repository: KitchenRepository
) : ViewModel() {

    private val searchQuery =
        MutableStateFlow("")

    private val shoppingFilter =
        MutableStateFlow(
            ShoppingFilter.ALL
        )

    val uiState =
        combine(
            repository.observeShoppingList(),
            searchQuery,
            shoppingFilter
        ) { items, query, filter ->

            val filteredItems =
                items.filter { item ->

                    val matchesQuery =
                        query.isBlank() ||
                            item.name.contains(
                                other = query.trim(),
                                ignoreCase = true
                            )

                    val matchesFilter =
                        when (filter) {

                            ShoppingFilter.ALL ->
                                true

                            ShoppingFilter.TO_BUY ->
                                !item.isPurchased

                            ShoppingFilter.PURCHASED ->
                                item.isPurchased
                        }

                    matchesQuery &&
                        matchesFilter
                }

            ShoppingListUiState(
                items = filteredItems,
                isLoading = false,
                searchQuery = query,
                filter = filter
            )
        }
        .stateIn(
            scope = viewModelScope,
            started =
                SharingStarted.WhileSubscribed(
                    stopTimeoutMillis = 5_000
                ),
            initialValue =
                ShoppingListUiState()
        )
    fun onSearchQueryChanged(
        query: String
    ) {
        searchQuery.value =
            query
    }

    fun onFilterChanged(
        filter: ShoppingFilter
    ) {
        shoppingFilter.value =
            filter
    }
    
    fun increaseQuantity(
        item: ShoppingItem
    ) {
        if (item.isPurchased) {
            return
        }

        changeQuantity(
            item = item,
            amount = item.unit.adjustmentStep
        )
    }

    fun decreaseQuantity(
        item: ShoppingItem
    ) {
        if (item.isPurchased) {
            return
        }

        changeQuantity(
            item = item,
            amount = -item.unit.adjustmentStep
        )
    }

    private fun changeQuantity(
        item: ShoppingItem,
        amount: Double
    ) {
        val minimumQuantity =
            item.unit.adjustmentStep

        val newQuantity =
            roundToTwoDecimals(
                (
                    item.quantity + amount
                ).coerceAtLeast(
                    minimumQuantity
                )
            )

        if (
            newQuantity ==
            item.quantity
        ) {
            return
        }

        viewModelScope.launch {
            repository.updateShoppingItem(
                item.copy(
                    quantity = newQuantity
                )
            )
        }
    }
    
    fun setQuantity(
    item: ShoppingItem,
    quantityText: String
) {
    if (item.isPurchased) {
        return
    }

    val quantity =
        quantityText
            .trim()
            .replace(',', '.')
            .toDoubleOrNull()

    if (
        quantity == null ||
        quantity <= 0
    ) {
        return
    }

    viewModelScope.launch {
        repository.updateShoppingItem(
            item.copy(
                quantity =
                    roundToTwoDecimals(
                        quantity
                    )
            )
        )
    }
}
    fun togglePurchased(
        item: ShoppingItem
    ) {
        viewModelScope.launch {

            /*
             * Linked Kitchen item:
             * marking it purchased automatically
             * restocks the corresponding Kitchen item.
             */
            if (
                !item.isPurchased &&
                item.kitchenItemId != null
            ) {
                repository
                    .restockKitchenFromShoppingItem(
                        item.copy(
                            isPurchased = true
                        )
                    )

                return@launch
            }

            /*
             * Manual Shopping item:
             * marking it purchased does not create a
             * Kitchen item yet because a storage
             * location still needs to be selected.
             */
            repository
                .toggleShoppingItemPurchased(
                    item
                )
        }
    }

    fun addManualItemToKitchen(
        item: ShoppingItem,
        location: StorageLocation
    ) {
        viewModelScope.launch {
            repository
                .addManualShoppingItemToKitchen(
                    item = item,
                    location = location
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

    private fun roundToTwoDecimals(
        value: Double
    ): Double {
        return round(
            value * 100.0
        ) / 100.0
    }
}