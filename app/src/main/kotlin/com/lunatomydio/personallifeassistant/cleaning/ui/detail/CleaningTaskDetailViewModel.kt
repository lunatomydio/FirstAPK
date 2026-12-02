package com.lunatomydio.personallifeassistant.cleaning.ui.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository
import java.time.LocalDate
import java.time.format.DateTimeParseException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CleaningTaskDetailViewModel(
    private val taskId: Long,
    private val repository: CleaningRepository
) : ViewModel() {

    private val localState =
        MutableStateFlow(
            CleaningTaskDetailUiState()
        )

    val uiState =
        combine(
            repository.observeTask(taskId),
            localState
        ) { task, local ->
            local.copy(
                task = task,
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
                    CleaningTaskDetailUiState()
            )

    fun markCleanedToday() {
        val task =
            uiState.value.task ?: return

        viewModelScope.launch {
            repository.markCleanedToday(
                task = task
            )
        }
    }

    fun startEdit() {
        val task =
            uiState.value.task ?: return

        localState.update {
            it.copy(
                showEditForm = true,
                editName = task.name,
                editArea = task.area,
                editNameError = null,
                editAreaError = null
            )
        }
    }

    fun cancelEdit() {
        localState.update {
            it.copy(
                showEditForm = false,
                editNameError = null,
                editAreaError = null
            )
        }
    }

    fun onEditNameChanged(
        value: String
    ) {
        localState.update {
            it.copy(
                editName = value,
                editNameError = null
            )
        }
    }

    fun onEditAreaChanged(
        value: String
    ) {
        localState.update {
            it.copy(
                editArea = value,
                editAreaError = null
            )
        }
    }

    fun saveEdit() {
        val current =
            uiState.value

        val task =
            current.task ?: return

        val name =
            current.editName.trim()

        val area =
            current.editArea.trim()

        val nameError =
            if (name.isBlank()) {
                "Task name is required"
            } else {
                null
            }

        val areaError =
            if (area.isBlank()) {
                "Area is required"
            } else {
                null
            }

        if (
            nameError != null ||
            areaError != null
        ) {
            localState.update {
                it.copy(
                    editNameError =
                        nameError,
                    editAreaError =
                        areaError
                )
            }

            return
        }

        viewModelScope.launch {
            repository.updateTask(
                task.copy(
                    name = name,
                    area = area
                )
            )

            localState.update {
                it.copy(
                    showEditForm = false,
                    editNameError = null,
                    editAreaError = null
                )
            }
        }
    }

    fun startDateEdit() {
        val task =
            uiState.value.task ?: return

        localState.update {
            it.copy(
                showDateForm = true,
                dateText =
                    task.lastCleanedDate
                        ?.toString()
                        ?: "",
                dateError = null
            )
        }
    }

    fun cancelDateEdit() {
        localState.update {
            it.copy(
                showDateForm = false,
                dateError = null
            )
        }
    }

    fun onDateChanged(
        value: String
    ) {
        localState.update {
            it.copy(
                dateText = value,
                dateError = null
            )
        }
    }

    fun saveDate() {
        val current =
            uiState.value

        val task =
            current.task ?: return

        val date =
            try {
                if (
                    current.dateText
                        .isBlank()
                ) {
                    null
                } else {
                    LocalDate.parse(
                        current.dateText
                            .trim()
                    )
                }
            } catch (
                _: DateTimeParseException
            ) {
                localState.update {
                    it.copy(
                        dateError =
                            "Use YYYY-MM-DD"
                    )
                }

                return
            }

        if (
            date != null &&
            date.isAfter(
                LocalDate.now()
            )
        ) {
            localState.update {
                it.copy(
                    dateError =
                        "Date cannot be in the future"
                )
            }

            return
        }

        viewModelScope.launch {
            repository.setLastCleanedDate(
                task = task,
                date = date
            )

            localState.update {
                it.copy(
                    showDateForm = false,
                    dateError = null
                )
            }
        }
    }

    fun resetLastCleanedDate() {
        val task =
            uiState.value.task ?: return

        viewModelScope.launch {
            repository.setLastCleanedDate(
                task = task,
                date = null
            )

            localState.update {
                it.copy(
                    showDateForm = false,
                    dateText = "",
                    dateError = null
                )
            }
        }
    }

    fun deleteTask() {
        val task =
            uiState.value.task ?: return

        viewModelScope.launch {
            repository.deleteTask(
                task
            )

            localState.update {
                it.copy(
                    isDeleted = true
                )
            }
        }
    }
}