package com.lunatomydio.personallifeassistant.home

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lunatomydio.personallifeassistant.R
import com.lunatomydio.personallifeassistant.ui.theme.CatPeach
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onKitchen: () -> Unit,
    onShopping: () -> Unit,
    onWardrobe: () -> Unit,
    onClothesShopping: () -> Unit,
    onCleaning: () -> Unit
) {
    Scaffold(
        containerColor =
            MaterialTheme.colorScheme.background,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Personal Life Assistant",
                        fontWeight =
                            FontWeight.Medium
                    )
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(
                    horizontal = 18.dp,
                    vertical = 12.dp
                ),
            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {
            CatAssistantCard(
                messages =
                    uiState.messages
            )

            Text(
                text = "My little world",
                style =
                    MaterialTheme.typography
                        .headlineSmall,
                fontWeight =
                    FontWeight.Bold,
                modifier =
                    Modifier.padding(
                        start = 4.dp
                    )
            )

            Row(
                modifier =
                    Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {
                HomeModuleCard(
                    emoji = "🥗",
                    title = "Kitchen",
                    subtitle =
                        "${uiState.kitchenItemCount} items",
                    backgroundImage = R.drawable.bg_kitchen,
                    onClick =
                        onKitchen,
                    modifier =
                        Modifier.weight(1f)
                )

                HomeModuleCard(
                    emoji = "👕",
                    title = "Wardrobe",
                    subtitle =
                        wardrobeSubtitle(
                            uiState
                        ),
                    backgroundImage = R.drawable.bg_wardrobe,
                    onClick =
                        onWardrobe,
                    modifier =
                        Modifier.weight(1f)
                )
            }

            Row(
                modifier =
                    Modifier.fillMaxWidth(),
                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {
                HomeModuleCard(
                    emoji = "🛒",
                    title = "Groceries",
                    subtitle =
                        "${uiState.shoppingItemCount} to buy",
                    backgroundImage = R.drawable.bg_cleaning,
                    onClick =
                        onShopping,
                    modifier =
                        Modifier.weight(1f)
                )

                HomeModuleCard(
                    emoji = "🛍️",
                    title = "Clothes Shop",
                    subtitle = "Clothing wishlist",
                    backgroundImage =
                        R.drawable.bg_clothes_shop,
                    onClick =
                        onClothesShopping,
                    modifier =
                        Modifier.weight(1f)
                )
            }

            CleaningModuleCard(
                subtitle =
                    cleaningSubtitle(
                        uiState
                    ),
                onClick =
                    onCleaning
            )

            Spacer(
                modifier =
                    Modifier.height(12.dp)
            )
        }
    }
}

@Composable
private fun CatAssistantCard(
    messages: List<String>
) {
    Card(
        modifier =
            Modifier.fillMaxWidth(),
        shape =
            RoundedCornerShape(28.dp),
        colors =
            CardDefaults.cardColors(
                containerColor =
                    CatPeach
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 20.dp,
                    vertical = 22.dp
                ),
            horizontalAlignment =
                Alignment.CenterHorizontally,
            verticalArrangement =
                Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "🐱",
                fontSize = 82.sp
            )

            if (messages.isEmpty()) {
                AssistantMessage(
                    text =
                        "Everything feels cozy today ✨"
                )
            } else {
                messages.forEach { message ->

                    AssistantMessage(
                        text = message
                    )
                }
            }
        }
    }
}

@Composable
private fun AssistantMessage(
    text: String
) {
    Text(
        text = text,
        style =
            MaterialTheme.typography
                .titleMedium,
        fontWeight =
            FontWeight.Medium,
        textAlign =
            TextAlign.Center
    )
}

@Composable
private fun HomeModuleCard(
    emoji: String,
    title: String,
    subtitle: String,
    @DrawableRes backgroundImage: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        shape =
            RoundedCornerShape(24.dp)
    ) {
        Box(
            modifier =
                Modifier.fillMaxWidth()
        ) {
            Image(
                painter =
                    painterResource(
                        backgroundImage
                    ),
                contentDescription = null,
                contentScale =
                    ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .blur(
                        radius = 8.dp
                    )
            )

            /*
             * Soft cream veil over the photo.
             *
             * Blur creates the decorative background.
             * The overlay keeps text readable.
             */
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        MaterialTheme
                            .colorScheme
                            .surface
                            .copy(
                                alpha = 0.48f
                            )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment =
                    Alignment.CenterHorizontally,
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = emoji,
                    fontSize = 36.sp
                )

                Text(
                    text = title,
                    style =
                        MaterialTheme.typography
                            .titleMedium,
                    fontWeight =
                        FontWeight.Bold,
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurface,
                    textAlign =
                        TextAlign.Center
                )

                Text(
                    text = subtitle,
                    style =
                        MaterialTheme.typography
                            .bodySmall,
                    color =
                        MaterialTheme
                            .colorScheme
                            .onSurface,
                    textAlign =
                        TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun CleaningModuleCard(
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier =
            Modifier.fillMaxWidth(),
        shape =
            RoundedCornerShape(24.dp)
    ) {
        Box(
            modifier =
                Modifier.fillMaxWidth()
        ) {
            Image(
                painter =
                    painterResource(
                        R.drawable.bg_cleaning
                    ),
                contentDescription = null,
                contentScale =
                    ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .blur(
                        radius = 8.dp
                    )
            )

            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        MaterialTheme
                            .colorScheme
                            .surface
                            .copy(
                                alpha = 0.48f
                            )
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(
                        horizontal = 20.dp,
                        vertical = 18.dp
                    ),
                verticalAlignment =
                    Alignment.CenterVertically,
                horizontalArrangement =
                    Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "🧹",
                    fontSize = 38.sp
                )

                Column(
                    modifier =
                        Modifier.weight(1f),
                    verticalArrangement =
                        Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Cleaning",
                        style =
                            MaterialTheme.typography
                                .titleMedium,
                        fontWeight =
                            FontWeight.Bold
                    )

                    Text(
                        text = subtitle,
                        style =
                            MaterialTheme.typography
                                .bodySmall
                    )
                }

                Text(
                    text = "›",
                    style =
                        MaterialTheme.typography
                            .headlineSmall
                )
            }
        }
    }
}

private fun wardrobeSubtitle(
    uiState: HomeUiState
): String {
    return if (
        uiState.dirtyClothesCount > 0
    ) {
        "${uiState.dirtyClothesCount} need care"
    } else {
        "${uiState.availableClothesCount} available"
    }
}

private fun cleaningSubtitle(
    uiState: HomeUiState
): String {
    if (
        uiState.cleaningTaskCount == 0
    ) {
        return "No tasks yet"
    }

    if (
        uiState.hasNeverCleanedTasks
    ) {
        return "${uiState.cleaningTaskCount} tasks · some never cleaned"
    }

    val average =
        uiState.averageDaysSinceCleaning
            ?: return "${uiState.cleaningTaskCount} tasks"

    val averageText =
        String.format(
            Locale.US,
            "%.1f",
            average
        )

    return "$averageText days average · ${uiState.cleaningTaskCount} tasks"
}