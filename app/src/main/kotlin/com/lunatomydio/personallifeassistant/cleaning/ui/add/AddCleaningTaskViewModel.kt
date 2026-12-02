package com.lunatomydio.personallifeassistant.cleaning.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository
import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddCleaningTaskViewModel(
    private val repository: CleaningRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AddCleaningTaskUiState()
        )

    val uiState:
        StateFlow<AddCleaningTaskUiState> =
        _uiState.asStateFlow()

    fun onAreaChanged(
        value: String
    ) {
        _uiState.update {
            it.copy(
                area = value,
                areaError = null
            )
        }
    }

    fun onNameChanged(
        value: String
    ) {
        _uiState.update {
            it.copy(
                name = value,
                nameError = null
            )
        }
    }

    fun save() {
        val state =
            _uiState.value

        val area =
            normalizeArea(
                state.area
            )

        val name =
            state.name.trim()

        val areaError =
            if (area.isBlank()) {
                "Area is required"
            } else {
                null
            }

        val nameError =
            if (name.isBlank()) {
                "Task name is required"
            } else {
                null
            }

        if (
            areaError != null ||
            nameError != null
        ) {
            _uiState.update {
                it.copy(
                    areaError = areaError,
                    nameError = nameError
                )
            }

            return
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isSaving = true
                )
            }

            repository.addTask(
                CleaningTask(
                    name = name,
                    area = area
                )
            )

            _uiState.update {
                it.copy(
                    isSaving = false,
                    isSaved = true
                )
            }
        }
    }

    private fun normalizeArea(
        value: String
    ): String {
        val trimmed =
            value.trim()

        if (trimmed.isBlank()) {
            return ""
        }

        return trimmed
            .lowercase()
            .replaceFirstChar {
                it.uppercase()
            }
    }
}