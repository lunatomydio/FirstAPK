package com.lunatomydio.personallifeassistant.wardrobe.ui.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository

class WardrobeInventoryViewModelFactory(
    private val repository: WardrobeRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                WardrobeInventoryViewModel::class.java
            )
        ) {
            return WardrobeInventoryViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}