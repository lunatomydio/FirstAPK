package com.lunatomydio.personallifeassistant.cleaning.ui

import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask

data class CleaningUiState(
    val tasks: List<CleaningTask> = emptyList(),
    val isLoading: Boolean = true
)