package com.lunatomydio.personallifeassistant.wardrobe.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeCategory
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WardrobeItemDetailScreen(
    uiState: WardrobeItemDetailUiState,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Garment details")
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
                    Text("Garment not found")
                }
            }

            else -> {
                val item = uiState.item

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(24.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = item.name,
                        style =
                            MaterialTheme.typography
                                .headlineMedium
                    )

                    Card(
                        modifier =
                            Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier =
                                Modifier.padding(16.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            DetailField(
                                label = "Category",
                                value =
                                    formatCategory(
                                        item.category
                                    )
                            )

                            DetailField(
                                label = "Color",
                                value =
                                    item.color.ifBlank {
                                        "Not set"
                                    }
                            )

                            DetailField(
                                label = "Status",
                                value =
                                    formatStatus(
                                        item.status
                                    )
                            )

                            DetailField(
                                label = "Notes",
                                value =
                                    item.notes.ifBlank {
                                        "No notes"
                                    }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DetailField(
    label: String,
    value: String
) {
    Column(
        verticalArrangement =
            Arrangement.spacedBy(2.dp)
    ) {
        Text(
            text = label,
            style =
                MaterialTheme.typography
                    .labelMedium
        )

        Text(
            text = value,
            style =
                MaterialTheme.typography
                    .bodyLarge
        )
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

private fun formatStatus(
    status: WardrobeStatus
): String {
    return when (status) {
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
}