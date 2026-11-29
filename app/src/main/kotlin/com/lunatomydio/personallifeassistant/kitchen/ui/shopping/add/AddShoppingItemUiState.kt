package com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add

import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit

data class AddShoppingItemUiState(
    val name: String = "",
    val quantity: String = "",
    val unit: QuantityUnit = QuantityUnit.PIECE,

    val nameError: String? = null,
    val quantityError: String? = null,

    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)