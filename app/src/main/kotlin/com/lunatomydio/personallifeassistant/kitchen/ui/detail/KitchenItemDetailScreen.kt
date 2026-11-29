package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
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
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatAdjustmentStep
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatQuantityWithUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KitchenItemDetailScreen(
    uiState: KitchenItemDetailUiState,
    onIncreaseQuantity: () -> Unit,
    onDecreaseQuantity: () -> Unit,
    onEdit: () -> Unit,
    onAddToShoppingList: () -> Unit,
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
                    Text("Item details")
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
                    verticalArrangement =
                        Arrangement.Center,
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.item == null -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement =
                        Arrangement.Center,
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        "Item not found"
                    )
                }
            }

            else -> {
                val item =
                    uiState.item

                val adjustment =
                    formatAdjustmentStep(
                        item.unit
                    )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(
                            16.dp
                        )
                ) {
                    Text(
                        text = item.name,
                        style =
                            MaterialTheme
                                .typography
                                .headlineMedium
                    )

                    Card(
                        modifier =
                            Modifier
                                .fillMaxWidth()
                    ) {
                        Column(
                            modifier =
                                Modifier.padding(
                                    16.dp
                                ),
                            verticalArrangement =
                                Arrangement
                                    .spacedBy(
                                        12.dp
                                    )
                        ) {
                            Text("Quantity")

                            Text(
                                text =
                                    formatQuantityWithUnit(
                                        quantity =
                                            item.quantity,
                                        unit =
                                            item.unit
                                    ),
                                style =
                                    MaterialTheme
                                        .typography
                                        .headlineSmall
                            )

                            if (
                                item.quantity == 0.0
                            ) {
                                Text(
                                    text =
                                        "OUT OF STOCK",
                                    color =
                                        MaterialTheme
                                            .colorScheme
                                            .error
                                )
                            }

                            Row(
                                horizontalArrangement =
                                    Arrangement
                                        .spacedBy(
                                            12.dp
                                        )
                            ) {
                                Button(
                                    onClick =
                                        onDecreaseQuantity,
                                    enabled =
                                        item.quantity > 0
                                ) {
                                    Text(
                                        "-$adjustment"
                                    )
                                }

                                Button(
                                    onClick =
                                        onIncreaseQuantity
                                ) {
                                    Text(
                                        "+$adjustment"
                                    )
                                }
                            }

                            Text(
                                text =
                                    "Location: ${
                                        formatName(
                                            item.location
                                                .name
                                        )
                                    }"
                            )

                            Text(
                                text =
                                    "Expiry date: ${
                                        item.expiryDate
                                            ?: "Not set"
                                    }"
                            )

                            if (
                                item.quantity == 0.0
                            ) {
                                Button(
                                    onClick =
                                        onAddToShoppingList,
                                    modifier =
                                        Modifier
                                            .fillMaxWidth()
                                ) {
                                    Text(
                                        "Add to shopping list"
                                    )
                                }
                            }

                            Button(
                                onClick = onEdit,
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                            ) {
                                Text("Edit")
                            }

                            TextButton(
                                onClick = {
                                    showDeleteConfirmation =
                                        true
                                },
                                modifier =
                                    Modifier
                                        .fillMaxWidth()
                            ) {
                                Text(
                                    "Delete item"
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDeleteConfirmation) {
        AlertDialog(
            onDismissRequest = {
                showDeleteConfirmation =
                    false
            },

            title = {
                Text("Delete item?")
            },

            text = {
                Text(
                    "This will permanently " +
                        "remove this item from " +
                        "your kitchen inventory."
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

private fun formatName(
    value: String
): String {
    return value
        .lowercase()
        .replaceFirstChar {
            it.uppercase()
        }
}