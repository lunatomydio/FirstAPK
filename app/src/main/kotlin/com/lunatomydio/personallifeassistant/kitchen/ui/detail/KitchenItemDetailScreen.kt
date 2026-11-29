package com.lunatomydio.personallifeassistant.kitchen.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KitchenItemDetailScreen(
    uiState: KitchenItemDetailUiState,
    onIncreaseQuantity: () -> Unit,
    onDecreaseQuantity: () -> Unit,
    onEdit: () -> Unit,
    onBack: () -> Unit
) {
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
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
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
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Item not found")
                }
            }

            else -> {
                val item = uiState.item

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Text(item.name)

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {

                            Text(
                                text = "Quantity: ${item.quantity} ${
                                    formatName(item.unit.name)
                                }"
                            )

                            Row(
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Button(
                                    onClick = onDecreaseQuantity,
                                    enabled = item.quantity > 0
                                ) {
                                    Text("-")
                                }

                                Button(
                                    onClick = onIncreaseQuantity
                                ) {
                                    Text("+")
                                }
                            }

                            Text(
                                text = "Location: ${
                                    formatName(item.location.name)
                                }"
                            )

                            Text(
                                text = "Expiry date: ${
                                    item.expiryDate ?: "Not set"
                                }"
                            )

                            Button(
                                onClick = onEdit,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Edit")
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatName(value: String): String {
    return value
        .lowercase()
        .replaceFirstChar { it.uppercase() }
}