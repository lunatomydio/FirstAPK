package com.lunatomydio.personallifeassistant.kitchen.ui.inventory

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.kitchen.domain.KitchenItem
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatQuantityWithUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventoryScreen(
    uiState: InventoryUiState,
    onAddItem: () -> Unit,
    onShoppingList: () -> Unit,
    onWardrobe: () -> Unit,
    onCleaning: () -> Unit,
    onItemClick: (Long) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Kitchen")
                },
                actions = {
                    TextButton(
                        onClick = onCleaning
                    ) {
                        Text("Cleaning")
                    }
                    TextButton(
                        onClick = onWardrobe
                    ) {
                        Text("Wardrobe")
                    }

                    TextButton(
                        onClick = onShoppingList
                    ) {
                        Text("Shopping")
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

            uiState.items.isEmpty() -> {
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
                        "Your inventory is empty"
                    )

                    Text(
                        text =
                            "Add food you have at home",
                        modifier =
                            Modifier.padding(
                                top = 8.dp,
                                bottom = 24.dp
                            )
                    )

                    Button(
                        onClick = onAddItem
                    ) {
                        Text("Add item")
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentPadding =
                        PaddingValues(16.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {
                    items(
                        items = uiState.items,
                        key = { it.id }
                    ) { item ->

                        KitchenItemCard(
                            item = item,
                            onClick = {
                                onItemClick(
                                    item.id
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun KitchenItemCard(
    item: KitchenItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier =
            Modifier.fillMaxWidth()
    ) {
        Column(
            modifier =
                Modifier.padding(16.dp),
            verticalArrangement =
                Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = item.name,
                style =
                    MaterialTheme.typography
                        .titleMedium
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

            Text(
                text =
                    formatName(
                        item.location.name
                    )
            )

            if (item.quantity == 0.0) {
                Text(
                    text = "OUT OF STOCK",
                    color =
                        MaterialTheme
                            .colorScheme
                            .error
                )
            }

            item.expiryDate?.let {
                expiry ->

                Text(
                    text =
                        "Expires: $expiry"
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