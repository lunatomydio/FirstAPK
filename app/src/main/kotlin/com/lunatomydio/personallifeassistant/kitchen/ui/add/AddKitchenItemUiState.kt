package com.lunatomydio.personallifeassistant.kitchen.ui.add

import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation

data class AddKitchenItemUiState(
    val name: String = "",
    val quantity: String = "",
    val unit: QuantityUnit = QuantityUnit.PIECE,
    val location: StorageLocation = StorageLocation.FRIDGE,
    val expiryDate: String = "",

    val nameError: String? = null,
    val quantityError: String? = null,
    val expiryDateError: String? = null,

    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)