package com.lunatomydio.personallifeassistant.wardrobe.shopping.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.ui.theme.ClothesPink
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.shopping.domain.ClothesShoppingItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClothesShoppingScreen(
    uiState: ClothesShoppingUiState,
    onAddItem: () -> Unit,
    onTogglePurchased: (ClothesShoppingItem) -> Unit,
    onAddToWardrobe: (ClothesShoppingItem) -> Unit,
    onDelete: (ClothesShoppingItem) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        containerColor =
            MaterialTheme.colorScheme.background,

        topBar = {
            TopAppBar(
                title = {
                    Text("Clothes Shop")
                },
                navigationIcon = {
                    TextButton(
                        onClick = onBack
                    ) {
                        Text("Back")
                    }
                }
            )
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddItem,
                containerColor =
                    ClothesPink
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
                        text = "Your clothes list is empty",
                        style =
                            MaterialTheme.typography
                                .headlineSmall
                    )

                    Text(
                        text =
                            "Add clothing you want to buy.",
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

                        ClothesShoppingItemCard(
                            item = item,

                            onTogglePurchased = {
                                onTogglePurchased(
                                    item
                                )
                            },

                            onAddToWardrobe = {
                                onAddToWardrobe(
                                    item
                                )
                            },

                            onDelete = {
                                onDelete(
                                    item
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
private fun ClothesShoppingItemCard(
    item: ClothesShoppingItem,
    onTogglePurchased: () -> Unit,
    onAddToWardrobe: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier =
            Modifier.fillMaxWidth(),
        shape =
            RoundedCornerShape(22.dp),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    ClothesPink
            )
    ) {
        Column(
            modifier =
                Modifier.padding(14.dp),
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
                        fontWeight =
                            FontWeight.Bold,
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
                            buildItemDescription(
                                item
                            ),
                        style =
                            MaterialTheme.typography
                                .bodyMedium
                    )
                }
            }

            if (item.isPurchased) {
                TextButton(
                    onClick =
                        onAddToWardrobe,
                    modifier =
                        Modifier.fillMaxWidth()
                ) {
                    Text("Add to Wardrobe")
                }
            }

            TextButton(
                onClick =
                    onDelete,
                modifier =
                    Modifier.fillMaxWidth()
            ) {
                Text("Remove")
            }
        }
    }
}

private fun buildItemDescription(
    item: ClothesShoppingItem
): String {
    val category =
        formatCategory(
            item.category
        )

    return if (
        item.color.isBlank()
    ) {
        category
    } else {
        "$category · ${item.color}"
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