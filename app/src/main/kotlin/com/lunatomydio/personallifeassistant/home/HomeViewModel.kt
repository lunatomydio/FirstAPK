package com.lunatomydio.personallifeassistant.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lunatomydio.personallifeassistant.cleaning.data.CleaningRepository
import com.lunatomydio.personallifeassistant.kitchen.data.KitchenRepository
import com.lunatomydio.personallifeassistant.wardrobe.data.WardrobeRepository
import com.lunatomydio.personallifeassistant.wardrobe.domain.WardrobeStatus
import java.time.LocalDate
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class HomeViewModel(
    kitchenRepository: KitchenRepository,
    wardrobeRepository: WardrobeRepository,
    cleaningRepository: CleaningRepository
) : ViewModel() {

    val uiState =
        combine(
            kitchenRepository.observeInventory(),
            kitchenRepository.observeShoppingList(),
            wardrobeRepository.observeWardrobe(),
            cleaningRepository.observeTasks()
        ) { kitchenItems, shoppingItems, clothes, cleaningTasks ->

            val availableClothesCount =
                clothes.count { item ->
                    item.status ==
                        WardrobeStatus.AVAILABLE
                }

            val dirtyClothesCount =
                clothes.count { item ->
                    item.status in setOf(
                        WardrobeStatus.WORN,
                        WardrobeStatus.LAUNDRY,
                        WardrobeStatus.DRYING,
                        WardrobeStatus.IRONING
                    )
                }

            val today =
                LocalDate.now()

            val cleaningAges =
                cleaningTasks.mapNotNull { task ->
                    task.daysSinceLastCleaned(
                        today = today
                    )
                }

            val hasNeverCleanedTasks =
                cleaningTasks.any { task ->
                    task.lastCleanedDate == null
                }

            val averageDaysSinceCleaning =
                if (cleaningAges.isEmpty()) {
                    null
                } else {
                    cleaningAges.average()
                }

            val messages =
                buildList {
                    if (
                        shoppingItems.size >
                        kitchenItems.size
                    ) {
                        add(
                            "I want healthy food 🥗"
                        )
                    }

                    if (
                        dirtyClothesCount >
                        availableClothesCount
                    ) {
                        add(
                            "I want fresh clothes 👕"
                        )
                    }

                    if (
                        hasNeverCleanedTasks ||
                        (
                            averageDaysSinceCleaning != null &&
                            averageDaysSinceCleaning > 2.0
                        )
                    ) {
                        add(
                            "I want a clean home 🧹"
                        )
                    }

                    if (isEmpty()) {
                        add(
                            "Everything feels good today ✨"
                        )
                    }
                }

            HomeUiState(
                kitchenItemCount =
                    kitchenItems.size,

                shoppingItemCount =
                    shoppingItems.size,

                availableClothesCount =
                    availableClothesCount,

                dirtyClothesCount =
                    dirtyClothesCount,

                cleaningTaskCount =
                    cleaningTasks.size,

                averageDaysSinceCleaning =
                    averageDaysSinceCleaning,

                hasNeverCleanedTasks =
                    hasNeverCleanedTasks,

                messages =
                    messages,

                isLoading = false
            )
        }
            .stateIn(
                scope = viewModelScope,
                started =
                    SharingStarted.WhileSubscribed(
                        stopTimeoutMillis = 5_000
                    ),
                initialValue =
                    HomeUiState()
            )
}