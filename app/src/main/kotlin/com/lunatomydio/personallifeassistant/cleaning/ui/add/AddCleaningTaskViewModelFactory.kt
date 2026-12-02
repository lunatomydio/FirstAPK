package com.lunatomydio.personallifeassistant.cleaning.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository

class AddCleaningTaskViewModelFactory(
    private val repository: CleaningRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                AddCleaningTaskViewModel::class.java
            )
        ) {
            return AddCleaningTaskViewModel(
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}