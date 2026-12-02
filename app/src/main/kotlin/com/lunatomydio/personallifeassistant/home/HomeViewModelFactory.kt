package com.lunatomydio.personallifeassistant.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository

class HomeViewModelFactory(
    private val kitchenRepository: KitchenRepository,
    private val wardrobeRepository: WardrobeRepository,
    private val cleaningRepository: CleaningRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                HomeViewModel::class.java
            )
        ) {
            return HomeViewModel(
                kitchenRepository =
                    kitchenRepository,
                wardrobeRepository =
                    wardrobeRepository,
                cleaningRepository =
                    cleaningRepository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}