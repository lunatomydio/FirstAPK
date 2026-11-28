package com.lunatomydio.personallifeassistant.kitchen.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import java.time.LocalDate
import java.time.format.DateTimeParseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AddKitchenItemViewModel(
    private val repository: KitchenRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        AddKitchenItemUiState()
    )

    val uiState: StateFlow<AddKitchenItemUiState> =
        _uiState.asStateFlow()

    fun onNameChanged(name: String) {
        _uiState.update {
            it.copy(
                name = name,
                nameError = null
            )
        }
    }

    fun onQuantityChanged(quantity: String) {
        _uiState.update {
            it.copy(
                quantity = quantity,
                quantityError = null
            )
        }
    }

    fun onUnitChanged(unit: QuantityUnit) {
        _uiState.update {
            it.copy(unit = unit)
        }
    }

    fun onLocationChanged(location: StorageLocation) {
        _uiState.update {
            it.copy(location = location)
        }
    }

    fun onExpiryDateChanged(expiryDate: String) {
        _uiState.update {
            it.copy(
                expiryDate = expiryDate,
                expiryDateError = null
            )
        }
    }

    fun save() {
        val state = _uiState.value

        val name = state.name.trim()
        val quantity = state.quantity.toDoubleOrNull()

        val parsedExpiryDate = try {
            if (state.expiryDate.isBlank()) {
                null
            } else {
                LocalDate.parse(state.expiryDate.trim())
            }
        } catch (_: DateTimeParseException) {
            null
        }

        val nameError =
            if (name.isBlank()) {
                "Name is required"
            } else {
                null
            }

        val quantityError =
            if (quantity == null || quantity <= 0) {
                "Quantity must be greater than 0"
            } else {
                null
            }

        val expiryDateError =
            if (
                state.expiryDate.isNotBlank() &&
                parsedExpiryDate == null
            ) {
                "Use YYYY-MM-DD"
            } else {
                null
            }

        if (
            nameError != null ||
            quantityError != null ||
            expiryDateError != null
        ) {
            _uiState.update {
                it.copy(
                    nameError = nameError,
                    quantityError = quantityError,
                    expiryDateError = expiryDateError
                )
            }

            return
        }

        val item = KitchenItem(
            name = name,
            quantity = quantity!!,
            unit = state.unit,
            location = state.location,
            expiryDate = parsedExpiryDate
        )

        viewModelScope.launch {

            _uiState.update {
                it.copy(isSaving = true)
            }

            repository.addItem(item)

            _uiState.update {
                it.copy(
                    isSaving = false,
                    isSaved = true
                )
            }
        }
    }
}