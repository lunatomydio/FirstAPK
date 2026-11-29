package com.lunatomydio.personallifeassistant.kitchen.ui.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository

class EditKitchenItemViewModelFactory(
    private val itemId: Long,
    private val repository: KitchenRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(EditKitchenItemViewModel::class.java)) {
            return EditKitchenItemViewModel(
                itemId = itemId,
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}