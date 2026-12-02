package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui.add

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddClothesShoppingItemScreen(
    uiState: AddClothesShoppingItemUiState,
    onNameChanged: (String) -> Unit,
    onCategoryChanged: (WardrobeCategory) -> Unit,
    onColorChanged: (String) -> Unit,
    onSave: () -> Unit,
    onBack: () -> Unit
) {
    var categoryExpanded by remember {
        mutableStateOf(false)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Add clothing wish")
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
                placeholder = {
                    Text(
                        "e.g. Black blouse"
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

            ExposedDropdownMenuBox(
                expanded =
                    categoryExpanded,
                onExpandedChange = {
                    categoryExpanded =
                        !categoryExpanded
                }
            ) {
                OutlinedTextField(
                    value =
                        formatCategory(
                            uiState.category
                        ),
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text("Category")
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults
                            .TrailingIcon(
                                expanded =
                                    categoryExpanded
                            )
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth()
                )

                DropdownMenu(
                    expanded =
                        categoryExpanded,
                    onDismissRequest = {
                        categoryExpanded =
                            false
                    }
                ) {
                    WardrobeCategory.entries
                        .forEach { category ->

                            DropdownMenuItem(
                                text = {
                                    Text(
                                        formatCategory(
                                            category
                                        )
                                    )
                                },
                                onClick = {
                                    onCategoryChanged(
                                        category
                                    )

                                    categoryExpanded =
                                        false
                                }
                            )
                        }
                }
            }

            OutlinedTextField(
                value = uiState.color,
                onValueChange =
                    onColorChanged,
                label = {
                    Text("Color")
                },
                placeholder = {
                    Text(
                        "e.g. Black, White, Beige"
                    )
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
                        "Add to Clothes Shop"
                    }
                )
            }
        }
    }
}

private fun formatCategory(
    category: WardrobeCategory
): String {
    return when (category) {
        WardrobeCategory.TOP ->
            "Top"

        WardrobeCategory.BOTTOM ->
            "Bottom"

        WardrobeCategory.DRESS ->
            "Dress"

        WardrobeCategory.OUTERWEAR ->
            "Outerwear"

        WardrobeCategory.SHOES ->
            "Shoes"

        WardrobeCategory.UNDERWEAR ->
            "Underwear"

        WardrobeCategory.ACCESSORY ->
            "Accessory"

        WardrobeCategory.OTHER ->
            "Other"
    }
}