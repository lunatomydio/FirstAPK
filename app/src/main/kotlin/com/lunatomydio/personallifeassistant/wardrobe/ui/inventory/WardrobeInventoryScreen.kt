package com.lunatomydio.personallifeassistant.wardrobe.ui.inventory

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
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeItem
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WardrobeInventoryScreen(
    uiState: WardrobeInventoryUiState,
    onAddItem: () -> Unit,
    onItemClick: (Long) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Wardrobe")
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
                        text = "Your wardrobe is empty",
                        style =
                            MaterialTheme.typography
                                .headlineSmall
                    )

                    Text(
                        text =
                            "Add your first garment to start tracking what is available to wear.",
                        modifier =
                            Modifier.padding(
                                top = 8.dp,
                                bottom = 24.dp
                            )
                    )

                    Button(
                        onClick = onAddItem
                    ) {
                        Text("Add garment")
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
                        key = {
                            it.id
                        }
                    ) { item ->

                        WardrobeItemCard(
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
private fun WardrobeItemCard(
    item: WardrobeItem,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier =
                Modifier.padding(16.dp),
            verticalArrangement =
                Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = item.name,
                style =
                    MaterialTheme.typography
                        .titleMedium
            )

            Text(
                text =
                    formatCategory(
                        item
                    )
            )

            if (item.color.isNotBlank()) {
                Text(
                    text =
                        "Color: ${item.color}"
                )
            }

            WardrobeStatusText(
                status = item.status
            )
        }
    }
}

@Composable
private fun WardrobeStatusText(
    status: WardrobeStatus
) {
    val text =
        when (status) {
            WardrobeStatus.AVAILABLE ->
                "Available"

            WardrobeStatus.WORN ->
                "Worn"

            WardrobeStatus.LAUNDRY ->
                "In laundry"

            WardrobeStatus.DRYING ->
                "Drying"

            WardrobeStatus.IRONING ->
                "Needs ironing"

            WardrobeStatus.STORAGE ->
                "In storage"
        }

    val color =
        when (status) {
            WardrobeStatus.AVAILABLE ->
                MaterialTheme.colorScheme.primary

            WardrobeStatus.WORN,
            WardrobeStatus.LAUNDRY,
            WardrobeStatus.DRYING,
            WardrobeStatus.IRONING ->
                MaterialTheme.colorScheme.error

            WardrobeStatus.STORAGE ->
                MaterialTheme.colorScheme.onSurfaceVariant
        }

    Text(
        text = text,
        color = color,
        style =
            MaterialTheme.typography
                .labelLarge
    )
}

private fun formatCategory(
    item: WardrobeItem
): String {
    return item.category.name
        .lowercase()
        .replaceFirstChar {
            it.uppercase()
        }
}