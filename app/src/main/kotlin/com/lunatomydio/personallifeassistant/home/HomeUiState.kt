package com.lunatomydio.personallifeassistant.home

data class HomeUiState(
    val kitchenItemCount: Int = 0,
    val shoppingItemCount: Int = 0,
    val availableClothesCount: Int = 0,
    val dirtyClothesCount: Int = 0,
    val cleaningTaskCount: Int = 0,
    val averageDaysSinceCleaning: Double? = null,
    val hasNeverCleanedTasks: Boolean = false,
    val messages: List<String> = emptyList(),
    val isLoading: Boolean = true
)
