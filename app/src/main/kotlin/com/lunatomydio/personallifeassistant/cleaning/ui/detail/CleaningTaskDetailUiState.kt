package com.lunatomydio.personallifeassistant.cleaning.ui.detail

import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask

data class CleaningTaskDetailUiState(
    val task: CleaningTask? = null,
    val isLoading: Boolean = true,
    val isDeleted: Boolean = false,

    val showEditForm: Boolean = false,
    val editName: String = "",
    val editArea: String = "",
    val editNameError: String? = null,
    val editAreaError: String? = null,

    val showDateForm: Boolean = false,
    val dateText: String = "",
    val dateError: String? = null
)