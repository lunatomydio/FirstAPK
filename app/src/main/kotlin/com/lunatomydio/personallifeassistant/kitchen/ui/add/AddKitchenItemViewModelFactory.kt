package com.lunatomydio.personallifeassistant.kitchen.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository

class AddKitchenItemViewModelFactory(
    private val repository: KitchenRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(AddKitchenItemViewModel::class.java)) {
            return AddKitchenItemViewModel(repository) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}