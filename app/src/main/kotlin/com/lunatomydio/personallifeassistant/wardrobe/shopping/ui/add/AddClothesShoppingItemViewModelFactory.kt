package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.wardrobe.shopping.data.ClothesShoppingRepository

class AddClothesShoppingItemViewModelFactory(
    private val repository:
        ClothesShoppingRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                AddClothesShoppingItemViewModel
                    ::class.java
            )
        ) {
            return AddClothesShoppingItemViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: " +
                modelClass.name
        )
    }
}