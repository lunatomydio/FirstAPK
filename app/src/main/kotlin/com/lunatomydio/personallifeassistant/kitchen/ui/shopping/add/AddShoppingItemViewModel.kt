package com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddShoppingItemViewModel(
    private val repository: KitchenRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            AddShoppingItemUiState()
        )

    val uiState:
        StateFlow<AddShoppingItemUiState> =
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

    fun onQuantityChanged(
        value: String
    ) {
        _uiState.update {
            it.copy(
                quantity = value,
                quantityError = null
            )
        }
    }

    fun onUnitChanged(
        value: QuantityUnit
    ) {
        _uiState.update {
            it.copy(
                unit = value
            )
        }
    }

    fun save() {
        val state =
            _uiState.value

        val name =
            state.name.trim()

        val quantity =
            state.quantity
                .trim()
                .replace(',', '.')
                .toDoubleOrNull()

        val nameError =
            if (name.isBlank()) {
                "Name is required"
            } else {
                null
            }

        val quantityError =
            if (
                quantity == null ||
                quantity <= 0
            ) {
                "Quantity must be greater than 0"
            } else {
                null
            }

        if (
            nameError != null ||
            quantityError != null
        ) {
            _uiState.update {
                it.copy(
                    nameError = nameError,
                    quantityError =
                        quantityError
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

            repository.addShoppingItem(
                ShoppingItem(
                    name = name,
                    quantity = quantity!!,
                    unit = state.unit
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