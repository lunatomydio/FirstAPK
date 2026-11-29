package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem

data class KitchenItemDetailUiState(
    val item: KitchenItem? = null,
    val isLoading: Boolean = true,
    val isDeleting: Boolean = false,
    val isDeleted: Boolean = false
)