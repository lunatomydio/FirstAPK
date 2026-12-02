package com.lunatomydio.personallifeassistant.cleaning.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository

class CleaningTaskDetailViewModelFactory(
    private val taskId: Long,
    private val repository: CleaningRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (
            modelClass.isAssignableFrom(
                CleaningTaskDetailViewModel::class.java
            )
        ) {
            return CleaningTaskDetailViewModel(
                taskId = taskId,
                repository = repository
            ) as T
        }

        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}