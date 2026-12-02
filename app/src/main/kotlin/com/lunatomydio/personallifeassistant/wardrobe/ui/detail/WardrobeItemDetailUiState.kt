package com.lunatomydio.personallifeassistant.wardrobe.ui.detail

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem

data class WardrobeItemDetailUiState(
    val item: WardrobeItem? = null,
    val isLoading: Boolean = true
)