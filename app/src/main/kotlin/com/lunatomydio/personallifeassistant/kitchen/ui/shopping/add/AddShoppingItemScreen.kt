package com.lunatomydio.personallifeassistant.kitchen.ui.shopping.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.kitchen.domain.QuantityUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddShoppingItemScreen(
    uiState: AddShoppingItemUiState,
    onNameChanged: (String) -> Unit,
    onQuantityChanged: (String) -> Unit,
    onUnitChanged:
        (QuantityUnit) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit
) {
    var unitExpanded by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Add shopping item")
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
                value = uiState.name,
                onValueChange =
                    onNameChanged,
                label = {
                    Text("Name")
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

            OutlinedTextField(
                value = uiState.quantity,
                onValueChange =
                    onQuantityChanged,
                label = {
                    Text("Quantity")
                },
                keyboardOptions =
                    KeyboardOptions(
                        keyboardType =
                            KeyboardType.Decimal
                    ),
                isError =
                    uiState.quantityError != null,
                supportingText = {
                    uiState.quantityError?.let {
                        Text(it)
                    }
                },
                singleLine = true,
                modifier =
                    Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = unitExpanded,
                onExpandedChange = {
                    unitExpanded =
                        !unitExpanded
                }
            ) {
                OutlinedTextField(
                    value =
                        formatName(
                            uiState.unit.name
                        ),
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text("Unit")
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults
                            .TrailingIcon(
                                expanded =
                                    unitExpanded
                            )
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                DropdownMenu(
                    expanded = unitExpanded,
                    onDismissRequest = {
                        unitExpanded = false
                    }
                ) {
                    QuantityUnit.entries
                        .forEach { unit ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        formatName(
                                            unit.name
                                        )
                                    )
                                },
                                onClick = {
                                    onUnitChanged(
                                        unit
                                    )

                                    unitExpanded =
                                        false
                                }
                            )
                        }
                }
            }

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
                        "Add to shopping list"
                    }
                )
            }
        }
    }
}

private fun formatName(
    value: String
): String {
    return value
        .lowercase()
        .replaceFirstChar {
            it.uppercase()
        }
}