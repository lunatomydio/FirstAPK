package com.lunatomydio.personallifeassistant.kitchen.ui.inventory

import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem

data class InventoryUiState(
    val items: List<KitchenItem> = emptyList(),
    val isLoading: Boolean = true
)