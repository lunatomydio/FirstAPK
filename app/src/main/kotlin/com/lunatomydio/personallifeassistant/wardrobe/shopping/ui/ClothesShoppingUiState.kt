package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui

import com.lunatomydio.personallifeassistant.wardrobe.shopping.domain.ClothesShoppingItem

data class ClothesShoppingUiState(
    val items: List<ClothesShoppingItem> =
        emptyList(),
    val isLoading: Boolean =
        true
)