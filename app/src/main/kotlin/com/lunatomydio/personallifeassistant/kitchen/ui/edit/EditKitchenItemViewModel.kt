package com.lunatomydio.personallifeassistant.kitchen.ui.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import java.time.LocalDate
import java.time.format.DateTimeParseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EditKitchenItemViewModel(
    private val itemId: Long,
    private val repository: KitchenRepository
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(
            EditKitchenItemUiState()
        )

    val uiState: StateFlow<EditKitchenItemUiState> =
        _uiState.asStateFlow()

    init {
        loadItem()
    }

    private fun loadItem() {
        viewModelScope.launch {

            val item =
                repository.getItem(itemId)

            if (item == null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        itemNotFound = true
                    )
                }

                return@launch
            }

            _uiState.value =
                EditKitchenItemUiState(
                    name = item.name,
                    quantity = item.quantity.toString(),
                    unit = item.unit,
                    location = item.location,
                    expiryDate =
                        item.expiryDate
                            ?.toString()
                            ?: "",
                    isLoading = false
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

    fun onLocationChanged(
        value: StorageLocation
    ) {
        _uiState.update {
            it.copy(
                location = value
            )
        }
    }

    fun onExpiryDateChanged(
        value: String
    ) {
        _uiState.update {
            it.copy(
                expiryDate = value,
                expiryDateError = null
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

        val parsedExpiryDate =
            parseExpiryDate(
                state.expiryDate
            )

        val nameError =
            if (name.isBlank()) {
                "Name is required"
            } else {
                null
            }

        val quantityError =
            if (
                quantity == null ||
                quantity < 0
            ) {
                "Quantity must be 0 or greater"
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

        viewModelScope.launch {

            val existingItem =
                repository.getItem(itemId)

            if (existingItem == null) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isSaving = false,
                        itemNotFound = true
                    )
                }

                return@launch
            }

            _uiState.update {
                it.copy(
                    isSaving = true
                )
            }

            repository.updateItem(
                existingItem.copy(
                    name = name,
                    quantity = quantity!!,
                    unit = state.unit,
                    location = state.location,
                    expiryDate = parsedExpiryDate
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

    private fun parseExpiryDate(
        value: String
    ): LocalDate? {

        if (value.isBlank()) {
            return null
        }

        return try {
            LocalDate.parse(
                value.trim()
            )
        } catch (
            _: DateTimeParseException
        ) {
            null
        }
    }
}