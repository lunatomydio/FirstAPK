package com.lunatomydio.personallifeassistant.cleaning.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CleaningTaskDetailScreen(
    uiState: CleaningTaskDetailUiState,
    onMarkCleanedToday: () -> Unit,
    onStartEdit: () -> Unit,
    onCancelEdit: () -> Unit,
    onEditNameChanged: (String) -> Unit,
    onEditAreaChanged: (String) -> Unit,
    onSaveEdit: () -> Unit,
    onStartDateEdit: () -> Unit,
    onCancelDateEdit: () -> Unit,
    onDateChanged: (String) -> Unit,
    onSaveDate: () -> Unit,
    onResetDate: () -> Unit,
    onDelete: () -> Unit,
    onBack: () -> Unit
) {
    var showDeleteConfirmation by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Cleaning task")
                },
                navigationIcon = {
                    TextButton(
                        onClick = onBack
                    ) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->

        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.task == null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Cleaning task not found")
                }
            }

            else -> {
                val task = uiState.task

                val daysSince =
                    task.daysSinceLastCleaned()

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = task.name,
                        style =
                            MaterialTheme.typography
                                .headlineMedium
                    )

                    Card(
                        modifier =
                            Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier =
                                Modifier.padding(16.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            DetailField(
                                label = "Area",
                                value = task.area
                            )

                            DetailField(
                                label = "Last cleaned",
                                value =
                                    formatLastCleanedDate(
                                        task.lastCleanedDate
                                    )
                            )

                            DetailField(
                                label = "Time elapsed",
                                value =
                                    formatElapsed(
                                        daysSince
                                    )
                            )
                        }
                    }

                    Button(
                        onClick = onMarkCleanedToday,
                        enabled = daysSince != 0L,
                        modifier =
                            Modifier.fillMaxWidth()
                    ) {
                        Text(
                            if (daysSince == 0L) {
                                "Cleaned today"
                            } else {
                                "Mark cleaned today"
                            }
                        )
                    }

                    Button(
                        onClick = onStartDateEdit,
                        modifier =
                            Modifier.fillMaxWidth()
                    ) {
                        Text(
                            "Correct last-cleaned date"
                        )
                    }

                    Button(
                        onClick = onStartEdit,
                        modifier =
                            Modifier.fillMaxWidth()
                    ) {
                        Text("Edit task")
                    }

                    TextButton(
                        onClick = {
                            showDeleteConfirmation =
                                true
                        },
                        modifier =
                            Modifier.fillMaxWidth()
                    ) {
                        Text("Delete task")
                    }
                }
            }
        }
    }

    if (uiState.showEditForm) {
        AlertDialog(
            onDismissRequest = onCancelEdit,

            title = {
                Text("Edit cleaning task")
            },

            text = {
                Column(
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.editArea,
                        onValueChange =
                            onEditAreaChanged,
                        label = {
                            Text("Area")
                        },
                        isError =
                            uiState.editAreaError != null,
                        supportingText = {
                            uiState.editAreaError
                                ?.let {
                                    Text(it)
                                }
                        },
                        singleLine = true,
                        modifier =
                            Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = uiState.editName,
                        onValueChange =
                            onEditNameChanged,
                        label = {
                            Text("Task")
                        },
                        isError =
                            uiState.editNameError != null,
                        supportingText = {
                            uiState.editNameError
                                ?.let {
                                    Text(it)
                                }
                        },
                        singleLine = true,
                        modifier =
                            Modifier.fillMaxWidth()
                    )
                }
            },

            confirmButton = {
                TextButton(
                    onClick = onSaveEdit
                ) {
                    Text("Save")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = onCancelEdit
                ) {
                    Text("Cancel")
                }
            }
        )
    }

    if (uiState.showDateForm) {
        AlertDialog(
            onDismissRequest =
                onCancelDateEdit,

            title = {
                Text(
                    "Correct last-cleaned date"
                )
            },

            text = {
                Column(
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "Enter the date you actually cleaned this task."
                    )

                    OutlinedTextField(
                        value = uiState.dateText,
                        onValueChange =
                            onDateChanged,
                        label = {
                            Text("Date")
                        },
                        placeholder = {
                            Text("YYYY-MM-DD")
                        },
                        isError =
                            uiState.dateError != null,
                        supportingText = {
                            uiState.dateError?.let {
                                Text(it)
                            }
                        },
                        singleLine = true,
                        modifier =
                            Modifier.fillMaxWidth()
                    )

                    Text(
                        text =
                            "Leave blank or use Reset to mark it as never cleaned.",
                        style =
                            MaterialTheme.typography
                                .bodySmall
                    )
                }
            },

            confirmButton = {
                TextButton(
                    onClick = onSaveDate
                ) {
                    Text("Save")
                }
            },

            dismissButton = {
                Column {
                    TextButton(
                        onClick = onResetDate
                    ) {
                        Text(
                            "Reset to never cleaned"
                        )
                    }

                    TextButton(
                        onClick = onCancelDateEdit
                    ) {
                        Text("Cancel")
                    }
                }
            }
        )
    }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = {
                showDeleteConfirmation =
                    false
            },

            title = {
                Text(
                    "Delete cleaning task?"
                )
            },

            text = {
                Text(
                    "This permanently removes this cleaning task and its last-cleaned date."
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation =
                            false

                        onDelete()
                    }
                ) {
                    Text("Delete")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirmation =
                            false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun DetailField(
    label: String,
    value: String
) {
    Column(
        verticalArrangement =
            Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = label,
            style =
                MaterialTheme.typography
                    .labelMedium
        )

        Text(
            text = value,
            style =
                MaterialTheme.typography
                    .bodyLarge
        )
    }
}

private fun formatLastCleanedDate(
    date: LocalDate?
): String {
    return when {
        date == null ->
            "Never"

        date == LocalDate.now() ->
            "Today"

        else ->
            date.toString()
    }
}

private fun formatElapsed(
    daysSince: Long?
): String {
    return when (daysSince) {
        null ->
            "Never cleaned"

        0L ->
            "Cleaned today"

        1L ->
            "1 day ago"

        else ->
            "$daysSince days ago"
    }
}