package com.lunatomydio.personallifeassistant.wardrobe.ui.inventory

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem

data class WardrobeInventoryUiState(
    val items: List<WardrobeItem> = emptyList(),
    val isLoading: Boolean = true
)