package com.lunatomydio.personallifeassistant.kitchen.ui.shopping

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.kitchen.domain.ShoppingItem
import com.lunatomydio.personallifeassistant.kitchen.ui.common.formatQuantityWithUnit

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreen(
    uiState: ShoppingListUiState,
    onAddItem: () -> Unit,
    onTogglePurchased:
        (ShoppingItem) -> Unit,
    onRestockKitchen:
        (ShoppingItem) -> Unit,
    onDelete:
        (ShoppingItem) -> Unit,
    onClearPurchased: () -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Shopping")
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
                            onClick =
                                onClearPurchased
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
                        "Your shopping list is empty"
                    )

                    Text(
                        text =
                            "Add items manually or " +
                                "from Kitchen inventory.",
                        modifier =
                            Modifier.padding(
                                top = 8.dp
                            )
                    )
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
                        key = {
                            it.id
                        }
                    ) { item ->
                        ShoppingItemCard(
                            item = item,

                            onTogglePurchased = {
                                onTogglePurchased(
                                    item
                                )
                            },

                            onRestockKitchen = {
                                onRestockKitchen(
                                    item
                                )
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
}

@Composable
private fun ShoppingItemCard(
    item: ShoppingItem,
    onTogglePurchased: () -> Unit,
    onRestockKitchen: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier =
            Modifier.fillMaxWidth()
    ) {
        Column(
            modifier =
                Modifier.padding(12.dp),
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
                            MaterialTheme.typography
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

            if (
                item.isPurchased &&
                item.kitchenItemId != null
            ) {
                TextButton(
                    onClick =
                        onRestockKitchen,
                    modifier =
                        Modifier.fillMaxWidth()
                ) {
                    Text(
                        "Restock kitchen"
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

            if (
                item.isPurchased &&
                item.kitchenItemId == null
            ) {
                Text(
                    text =
                        "This manual item is not " +
                            "linked to Kitchen inventory.",
                    style =
                        MaterialTheme.typography
                            .bodySmall
                )
            }
        }
    }
}