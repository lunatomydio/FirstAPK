package com.lunatomydio.personallifeassistant.wardrobe.ui.add

import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus

data class AddWardrobeItemUiState(
    val name: String = "",
    val category: WardrobeCategory =
        WardrobeCategory.TOP,
    val color: String = "",
    val status: WardrobeStatus =
        WardrobeStatus.AVAILABLE,
    val notes: String = "",

    val nameError: String? = null,

    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)