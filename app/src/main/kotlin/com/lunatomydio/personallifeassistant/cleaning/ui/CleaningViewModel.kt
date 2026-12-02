package com.lunatomydio.personallifeassistant.cleaning.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository
import com.lunatomydio.personallifeassistant.cleaning.domain.CleaningTask
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CleaningViewModel(
    private val repository: CleaningRepository
) : ViewModel() {

    val uiState =
        repository
            .observeTasks()
            .map { tasks ->
                CleaningUiState(
                    tasks = tasks,
                    isLoading = false
                )
            }
            .stateIn(
                scope = viewModelScope,
                started =
                    SharingStarted.WhileSubscribed(
                        stopTimeoutMillis = 5_000
                    ),
                initialValue =
                    CleaningUiState()
            )

    init {
        seedDefaultTasks()
    }

    private fun seedDefaultTasks() {
        viewModelScope.launch {
            repository
                .seedDefaultTasksIfNeeded()
        }
    }

    fun markCleanedToday(
        task: CleaningTask
    ) {
        viewModelScope.launch {
            repository
                .markCleanedToday(task)
        }
    }
}