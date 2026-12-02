package com.lunatomydio.personallifeassistant.cleaning.ui.add

data class AddCleaningTaskUiState(
    val area: String = "",
    val name: String = "",

    val areaError: String? = null,
    val nameError: String? = null,

    val isSaving: Boolean = false,
    val isSaved: Boolean = false
)