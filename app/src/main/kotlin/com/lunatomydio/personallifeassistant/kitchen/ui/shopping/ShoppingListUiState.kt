package com.lunatomydio.personallifeassistant.kitchen.ui.shopping

import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem

data class ShoppingListUiState(
    val items: List<ShoppingItem> =
        emptyList(),

    val isLoading: Boolean =
        true,

    val searchQuery: String =
        "",

    val filter: ShoppingFilter =
        ShoppingFilter.ALL
)