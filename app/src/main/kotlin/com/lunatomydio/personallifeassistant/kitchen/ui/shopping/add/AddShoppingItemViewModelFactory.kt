package com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository

class AddShoppingItemViewModelFactory(
    private val repository:
        KitchenRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (
            modelClass.isAssignableFrom(
                AddShoppingItemViewModel::class.java
            )
        ) {
            return AddShoppingItemViewModel(
                repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: " +
                modelClass.name
        )
    }
}