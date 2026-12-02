package com.lunatomydio.personallifeassistant.kitchen.ui.shopping
import androidx.compose.foundation.text.KeyboardOptions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.FilterChip

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType

import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import com.lunatomydio.personallifeassistant.kitchen.domain.StorageLocation
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatAdjustmentStep
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatQuantityWithUnit
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatQuantity

@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun ShoppingListScreen(
    uiState: ShoppingListUiState,
    onSearchQueryChanged: (String) -> Unit,
    onFilterChanged: (ShoppingFilter) -> Unit,
    onAddItem: () -> Unit,
    onTogglePurchased: (ShoppingItem) -> Unit,
    onIncreaseQuantity: (ShoppingItem) -> Unit,
    onDecreaseQuantity: (ShoppingItem) -> Unit,
    onSetQuantity: (ShoppingItem, String) -> Unit,
    onAddManualItemToKitchen:
        (ShoppingItem, StorageLocation) -> Unit,
    onDelete: (ShoppingItem) -> Unit,
    onClearPurchased: () -> Unit,
    onBack: () -> Unit
) {
    var itemToImport by remember {
        mutableStateOf<ShoppingItem?>(null)
    }
    var itemToEditQuantity by remember {
        mutableStateOf<ShoppingItem?>(null)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Groceries")
                },
                navigationIcon = {
                    TextButton(
                        onClick = onBack
                    ) {
                        Text("Back")
                    }
                },
                actions = {
                    if (
                        uiState.items.any {
                            it.isPurchased
                        }
                    ) {
                        TextButton(
                            onClick = onClearPurchased
                        ) {
                            Text("Clear bought")
                        }
                    }
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddItem
            ) {
                Text("+")
            }
        }
    ) { padding ->
                Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {

            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChanged,
                label = {
                    Text("Search Groceries")
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        start = 16.dp,
                        end = 16.dp,
                        top = 12.dp
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 16.dp,
                        vertical = 8.dp
                    ),
                horizontalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {

                FilterChip(
                    selected =
                        uiState.filter ==
                            ShoppingFilter.ALL,
                    onClick = {
                        onFilterChanged(
                            ShoppingFilter.ALL
                        )
                    },
                    label = {
                        Text("All")
                    }
                )

                FilterChip(
                    selected =
                        uiState.filter ==
                            ShoppingFilter.TO_BUY,
                    onClick = {
                        onFilterChanged(
                            ShoppingFilter.TO_BUY
                        )
                    },
                    label = {
                        Text("To buy")
                    }
                )

                FilterChip(
                    selected =
                        uiState.filter ==
                            ShoppingFilter.PURCHASED,
                    onClick = {
                        onFilterChanged(
                            ShoppingFilter.PURCHASED
                        )
                    },
                    label = {
                        Text("Bought")
                    }
                )
            }

        when {
            uiState.isLoading -> {
                Column(
                    modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                    verticalArrangement =
                        Arrangement.Center,
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            }

            uiState.items.isEmpty() -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(24.dp),
                    verticalArrangement =
                        Arrangement.Center,
                    horizontalAlignment =
                        Alignment.CenterHorizontally
                ) {
                    Text(
                        when {
                            uiState.searchQuery.isNotBlank() ->
                                "No items match \"${uiState.searchQuery}\""

                            uiState.filter ==
                                ShoppingFilter.TO_BUY ->
                                "No items to buy"

                            uiState.filter ==
                                ShoppingFilter.PURCHASED ->
                                "No bought items"

                            else ->
                                "Your grocery list is empty"
                        }
                    )
                    Text(
                        text =
                            "Add groceries manually or from Kitchen inventory.",
                        modifier = Modifier.padding(
                            top = 8.dp
                        )
                    )
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f),
                    contentPadding =
                        PaddingValues(16.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = uiState.items,
                        key = { it.id }
                    ) { item ->

                        ShoppingItemCard(
                            item = item,

                            onTogglePurchased = {
                                onTogglePurchased(item)
                            },

                            onIncreaseQuantity = {
                                onIncreaseQuantity(item)
                            },

                            onDecreaseQuantity = {
                                onDecreaseQuantity(item)
                            },

                            onEditQuantity = {
                                itemToEditQuantity = item
                            },

                            onAddToKitchen = {
                                itemToImport = item
                            },

                            onDelete = {
                                onDelete(item)
                            }
                        )
                    }
                }
            }
        }
    }

    itemToImport?.let { item ->

        StorageLocationDialog(
            itemName = item.name,

            onLocationSelected = { location ->

                onAddManualItemToKitchen(
                    item,
                    location
                )

                itemToImport = null
            },

            onDismiss = {
                itemToImport = null
            }
        )
    }

    itemToEditQuantity?.let { item ->

        EditShoppingQuantityDialog(
            item = item,

            onSave = { value ->

                onSetQuantity(
                    item,
                    value
                )

                itemToEditQuantity = null
            },

            onDismiss = {
                itemToEditQuantity = null
            }
        )
    }
}
}

@Composable
private fun ShoppingItemCard(
    item: ShoppingItem,
    onTogglePurchased: () -> Unit,
    onIncreaseQuantity: () -> Unit,
    onDecreaseQuantity: () -> Unit,
    onEditQuantity: () -> Unit,
    onAddToKitchen: () -> Unit,
    onDelete: () -> Unit
)  {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(
                12.dp
            ),
            verticalArrangement =
                Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier =
                    Modifier.fillMaxWidth(),
                verticalAlignment =
                    Alignment.CenterVertically
            ) {
                Checkbox(
                    checked =
                        item.isPurchased,

                    onCheckedChange = {
                        onTogglePurchased()
                    }
                )

                Column(
                    modifier =
                        Modifier.weight(1f)
                ) {
                    Text(
                        text = item.name,

                        style =
                            MaterialTheme
                                .typography
                                .titleMedium,

                        textDecoration =
                            if (
                                item.isPurchased
                            ) {
                                TextDecoration
                                    .LineThrough
                            } else {
                                TextDecoration.None
                            }
                    )

                    Text(
                        text =
                            formatQuantityWithUnit(
                                quantity =
                                    item.quantity,
                                unit =
                                    item.unit
                            )
                    )
                }

            }

            /*
             * Manual Shopping item:
             *
             * purchased=true
             * kitchenItemId=null
             *
             * We now know it was bought, but we still need
             * the user to tell us where it belongs.
             */
            if (!item.isPurchased) {
                val step =
                    formatAdjustmentStep(
                        item.unit
                    )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement =
                        Arrangement.spacedBy(12.dp),
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {
                    Button(
                        onClick =
                            onDecreaseQuantity,
                        enabled =
                            item.quantity >
                                item.unit.adjustmentStep
                    ) {
                        Text("-$step")
                    }

                    Button(
                        onClick =
                            onIncreaseQuantity
                    ) {
                        Text("+$step")
                    }

                }
                TextButton(
                    onClick = onEditQuantity,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Edit quantity")
                }
            }
            if (
                item.isPurchased &&
                item.kitchenItemId == null
            ) {
                TextButton(
                    onClick =
                        onAddToKitchen,
                    modifier =
                        Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Add to Kitchen"
                    )
                }
            }

            TextButton(
                onClick = onDelete,
                modifier =
                    Modifier.fillMaxWidth()
            ) {
                Text("Remove")
            }
        }
    }
}
@Composable
private fun EditShoppingQuantityDialog(
    item: ShoppingItem,
    onSave: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var quantityText by remember(
        item.id
    ) {
        mutableStateOf(
            formatQuantity(
                item.quantity
            )
        )
    }

    val parsedQuantity =
        quantityText
            .trim()
            .replace(',', '.')
            .toDoubleOrNull()

    val isValid =
        parsedQuantity != null &&
            parsedQuantity > 0

    AlertDialog(
        onDismissRequest =
            onDismiss,

        title = {
            Text(
                "Edit ${item.name} quantity"
            )
        },

        text = {
            Column(
                verticalArrangement =
                    Arrangement.spacedBy(
                        12.dp
                    )
            ) {
                Text(
                    "Unit: ${item.unit.shortLabel}"
                )

                OutlinedTextField(
                    value =
                        quantityText,

                    onValueChange = {
                        quantityText = it
                    },

                    label = {
                        Text("Quantity")
                    },

                    keyboardOptions =
                        KeyboardOptions(
                            keyboardType =
                                KeyboardType.Decimal
                        ),

                    isError =
                        quantityText.isNotBlank() &&
                            !isValid,

                    supportingText = {
                        if (
                            quantityText.isNotBlank() &&
                            !isValid
                        ) {
                            Text(
                                "Quantity must be greater than 0"
                            )
                        }
                    },

                    singleLine = true
                )
            }
        },

        confirmButton = {
            TextButton(
                onClick = {
                    onSave(
                        quantityText
                    )
                },
                enabled =
                    isValid
            ) {
                Text("Save")
            }
        },

        dismissButton = {
            TextButton(
                onClick =
                    onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}
@Composable
private fun StorageLocationDialog(
    itemName: String,
    onLocationSelected:
        (StorageLocation) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest =
            onDismiss,

        title = {
            Text(
                "Add $itemName to Kitchen"
            )
        },

        text = {
            Column(
                verticalArrangement =
                    Arrangement.spacedBy(
                        4.dp
                    )
            ) {
                Text(
                    "Where should this item be stored?"
                )

                StorageLocation.entries
                    .forEach { location ->

                        TextButton(
                            onClick = {
                                onLocationSelected(
                                    location
                                )
                            },
                            modifier =
                                Modifier.fillMaxWidth()
                        ) {
                            Text(
                                formatLocation(
                                    location
                                )
                            )
                        }
                    }
            }
        },

        confirmButton = {},

        dismissButton = {
            TextButton(
                onClick =
                    onDismiss
            ) {
                Text("Cancel")
            }
        }
    )
}

private fun formatLocation(
    location: StorageLocation
): String {
    return location.name
        .lowercase()
        .replaceFirstChar {
            it.uppercase()
        }
}