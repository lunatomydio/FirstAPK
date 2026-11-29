package com.lunatomydio.personallifeassistant.kitchen.ui.shopping

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository

class ShoppingListViewModelFactory(
    private val repository: KitchenRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                ShoppingListViewModel::class.java
            )
        ) {
            return ShoppingListViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}