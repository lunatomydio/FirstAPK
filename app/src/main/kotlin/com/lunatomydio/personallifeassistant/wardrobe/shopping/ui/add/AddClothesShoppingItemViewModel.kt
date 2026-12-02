package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.shopping.data.ClothesShoppingRepository
import com.lunatomydio.personallifeassistant.wardrobe.shopping.domain.ClothesShoppingItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddClothesShoppingItemViewModel(
    private val repository: ClothesShoppingRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AddClothesShoppingItemUiState()
        )

    val uiState:
        StateFlow<AddClothesShoppingItemUiState> =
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

    fun save() {
        val state =
            _uiState.value

        val name =
            state.name.trim()

        val color =
            state.color.trim()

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
                ClothesShoppingItem(
                    name = name,
                    category =
                        state.category,
                    color = color,
                    isPurchased = false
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