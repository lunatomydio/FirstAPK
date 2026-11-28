package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository

class KitchenItemDetailViewModelFactory(
    private val itemId: Long,
    private val repository: KitchenRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (
            modelClass.isAssignableFrom(
                KitchenItemDetailViewModel::class.java
            )
        ) {
            return KitchenItemDetailViewModel(
                itemId = itemId,
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}