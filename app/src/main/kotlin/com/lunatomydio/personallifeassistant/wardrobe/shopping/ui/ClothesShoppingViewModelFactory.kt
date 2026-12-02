package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.wardrobe.shopping.data.ClothesShoppingRepository

class ClothesShoppingViewModelFactory(
    private val repository:
        ClothesShoppingRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                ClothesShoppingViewModel::class.java
            )
        ) {
            return ClothesShoppingViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}