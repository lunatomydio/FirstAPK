package com.lunatomydio.personallifeassistant.wardrobe.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddWardrobeItemViewModel(
    private val repository: WardrobeRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AddWardrobeItemUiState()
        )

    val uiState:
        StateFlow<AddWardrobeItemUiState> =
        _uiState.asStateFlow()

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

    fun onCategoryChanged(
        value: WardrobeCategory
    ) {
        _uiState.update {
            it.copy(
                category = value
            )
        }
    }

    fun onColorChanged(
        value: String
    ) {
        _uiState.update {
            it.copy(
                color = value
            )
        }
    }

    fun onStatusChanged(
        value: WardrobeStatus
    ) {
        _uiState.update {
            it.copy(
                status = value
            )
        }
    }

    fun onNotesChanged(
        value: String
    ) {
        _uiState.update {
            it.copy(
                notes = value
            )
        }
    }

    fun save() {
        val state =
            _uiState.value

        val name =
            state.name.trim()

        if (name.isBlank()) {
            _uiState.update {
                it.copy(
                    nameError =
                        "Name is required"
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

            repository.addItem(
                WardrobeItem(
                    name = name,
                    category =
                        state.category,
                    color =
                        state.color.trim(),
                    status =
                        state.status,
                    notes =
                        state.notes.trim()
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
}