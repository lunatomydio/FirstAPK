package com.lunatomydio.personallifeassistant.wardrobe.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository

class AddWardrobeItemViewModelFactory(
    private val repository:
        WardrobeRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                AddWardrobeItemViewModel::class.java
            )
        ) {
            return AddWardrobeItemViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}