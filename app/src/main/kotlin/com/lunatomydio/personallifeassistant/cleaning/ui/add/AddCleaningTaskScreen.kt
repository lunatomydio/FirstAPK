package com.lunatomydio.personallifeassistant.cleaning.ui.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCleaningTaskScreen(
    uiState: AddCleaningTaskUiState,
    onAreaChanged: (String) -> Unit,
    onNameChanged: (String) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Add cleaning task")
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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = uiState.area,
                onValueChange = onAreaChanged,
                label = {
                    Text("Area")
                },
                placeholder = {
                    Text(
                        "e.g. Bedroom, Bathroom, Balcony"
                    )
                },
                isError =
                    uiState.areaError != null,
                supportingText = {
                    uiState.areaError?.let {
                        Text(it)
                    }
                },
                singleLine = true,
                modifier =
                    Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = uiState.name,
                onValueChange = onNameChanged,
                label = {
                    Text("Task")
                },
                placeholder = {
                    Text(
                        "e.g. Mirror, Vacuum, Mop floor"
                    )
                },
                isError =
                    uiState.nameError != null,
                supportingText = {
                    uiState.nameError?.let {
                        Text(it)
                    }
                },
                singleLine = true,
                modifier =
                    Modifier.fillMaxWidth()
            )

            Button(
                onClick = onSave,
                enabled =
                    !uiState.isSaving,
                modifier =
                    Modifier.fillMaxWidth()
            ) {
                Text(
                    if (uiState.isSaving) {
                        "Saving..."
                    } else {
                        "Save task"
                    }
                )
            }
        }
    }
}