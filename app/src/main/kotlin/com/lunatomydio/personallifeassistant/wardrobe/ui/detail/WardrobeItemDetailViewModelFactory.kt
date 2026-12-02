package com.lunatomydio.personallifeassistant.wardrobe.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository

class WardrobeItemDetailViewModelFactory(
    private val itemId: Long,
    private val repository: WardrobeRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (
            modelClass.isAssignableFrom(
                WardrobeItemDetailViewModel::class.java
            )
        ) {
            return WardrobeItemDetailViewModel(
                itemId = itemId,
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}