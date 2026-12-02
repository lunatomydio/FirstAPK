package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory

data class AddClothesShoppingItemUiState(
    val name: String = "",
    val category: WardrobeCategory =
        WardrobeCategory.TOP,
    val color: String = "",

    val nameError: String? = null,

    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)